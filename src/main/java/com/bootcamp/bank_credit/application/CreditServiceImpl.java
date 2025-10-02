// application/CreditServiceImpl.java
package com.bootcamp.bank_credit.application;

import com.bootcamp.bank_credit.domain.exception.BusinessException;
import com.bootcamp.bank_credit.domain.model.*;
import com.bootcamp.bank_credit.domain.port.in.CreditUseCase;
import com.bootcamp.bank_credit.domain.port.out.CreditRepositoryPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Instant;

@Slf4j
@Service
@RequiredArgsConstructor
public class CreditServiceImpl implements CreditUseCase {

    private final CreditRepositoryPort repo;

    @Override
    public Mono<Credit> create(Credit c) {
        c.setCreatedAt(Instant.now());
        c.setStatus(CreditStatus.ACTIVE);
        // Personal: un único crédito ACTIVE
        Mono<Void> rule = (c.getCustomerType() == CustomerType.PERSONAL)
                ? repo.existsActiveForPersonal(c.getCustomerId())
                .flatMap(exists -> exists
                        ? Mono.error(new BusinessException("Cliente PERSONAL ya posee un crédito ACTIVE"))
                        : Mono.empty())
                : Mono.empty();

        // outstanding inicial = principal si no viene
        if (c.getOutstanding() == null) c.setOutstanding(c.getPrincipal());

        return rule.then(repo.save(c));
    }

    @Override public Mono<Credit> getById(String id) { return repo.findById(id); }

    @Override public Flux<Credit> getByCustomer(String customerId) { return repo.findByCustomerId(customerId); }

    @Override
    public Mono<Credit> close(String id) {
        return repo.findById(id)
                .switchIfEmpty(Mono.error(new BusinessException("Crédito no existe")))
                .flatMap(cr -> {
                    if (cr.getOutstanding() != null && cr.getOutstanding().signum() == 0)
                        return repo.changeStatus(id, CreditStatus.CLOSED);
                    return Mono.error(new BusinessException("No puede cerrarse: outstanding > 0"));
                });
    }

    @Override
    public Mono<Credit> cancel(String id) {
        return repo.changeStatus(id, CreditStatus.CANCELLED);
    }
}
