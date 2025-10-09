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
        return Mono.justOrEmpty(payment)
                .switchIfEmpty(Mono.error(new BusinessException("Body requerido")))
                .filter(p -> p.getAmount() != null && p.getAmount().signum() > 0)
                .switchIfEmpty(Mono.error(new BusinessException("El pago debe ser > 0")))
                .map(p -> { p.setTimestamp(Instant.now()); return p; })
                .flatMap(p ->
                        creditRepo.findById(p.getCreditId())
                                .switchIfEmpty(Mono.error(new BusinessException("Crédito no existe")))
                                .flatMap(c -> {
                                    if (c.getStatus() != CreditStatus.ACTIVE)
                                        return Mono.error(new BusinessException("Crédito no está ACTIVE"));

                                    BigDecimal newOutstanding =
                                            nz(c.getOutstanding()).subtract(p.getAmount());
                                    if (newOutstanding.signum() < 0) newOutstanding = BigDecimal.ZERO;

                                    c.setOutstanding(newOutstanding);

                                    // Persistimos pago y luego crédito actualizado
                                    return payRepo.save(p)
                                            .then(creditRepo.save(c))
                                            .thenReturn(p);
                                })
                );
    }

    private static BigDecimal nz(BigDecimal v) {
        return v == null ? BigDecimal.ZERO : v;
    }

    @Override
    public Flux<CreditPayment> listByCredit(String creditId) {
        return payRepo.findByCreditId(creditId);
    }
}
