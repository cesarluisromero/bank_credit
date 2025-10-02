// application/CreditPaymentServiceImpl.java
package com.bootcamp.bank_credit.application;

import com.bootcamp.bank_credit.domain.exception.BusinessException;
import com.bootcamp.bank_credit.domain.model.*;
import com.bootcamp.bank_credit.domain.port.in.CreditPaymentUseCase;
import com.bootcamp.bank_credit.domain.port.out.CreditPaymentRepositoryPort;
import com.bootcamp.bank_credit.domain.port.out.CreditRepositoryPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.time.Instant;

@Slf4j
@Service
@RequiredArgsConstructor
public class CreditPaymentServiceImpl implements CreditPaymentUseCase {

    private final CreditPaymentRepositoryPort payRepo;
    private final CreditRepositoryPort creditRepo;

    @Override
    public Mono<CreditPayment> add(CreditPayment payment) {
        if (payment.getAmount() == null || payment.getAmount().signum() <= 0)
            return Mono.error(new BusinessException("El pago debe ser > 0"));

        payment.setTimestamp(Instant.now());

        return creditRepo.findById(payment.getCreditId())
                .switchIfEmpty(Mono.error(new BusinessException("Crédito no existe")))
                .flatMap(c -> {
                    if (c.getStatus() != CreditStatus.ACTIVE)
                        return Mono.error(new BusinessException("Crédito no está ACTIVE"));

                    BigDecimal newOutstanding = c.getOutstanding().subtract(payment.getAmount());
                    if (newOutstanding.signum() < 0) newOutstanding = BigDecimal.ZERO; // no negativo

                    c.setOutstanding(newOutstanding);
                    // Persistir: primero pago, luego credit actualizado (o viceversa según preferencia)
                    return payRepo.save(payment)
                            .then(creditRepo.save(c))
                            .thenReturn(payment);
                });
    }

    @Override
    public Flux<CreditPayment> listByCredit(String creditId) {
        return payRepo.findByCreditId(creditId);
    }
}
