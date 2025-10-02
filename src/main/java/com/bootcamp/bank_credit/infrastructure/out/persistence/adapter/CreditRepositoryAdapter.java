// infrastructure/out/persistence/adapter/CreditRepositoryAdapter.java
package com.bootcamp.bank_credit.infrastructure.out.persistence.adapter;

import com.bootcamp.bank_credit.domain.model.*;
import com.bootcamp.bank_credit.domain.port.out.CreditRepositoryPort;
import com.bootcamp.bank_credit.infrastructure.out.persistence.document.CreditDocument;
import com.bootcamp.bank_credit.infrastructure.out.persistence.repository.CreditRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class CreditRepositoryAdapter implements CreditRepositoryPort {

    private final CreditRepository repo;

    private static Credit toDomain(CreditDocument d) {
        Credit c = new Credit();
        c.setId(d.getId());
        c.setCustomerId(d.getCustomerId());
        c.setCustomerType(d.getCustomerType());
        c.setPrincipal(d.getPrincipal());
        c.setOutstanding(d.getOutstanding());
        c.setRate(d.getRate());
        c.setTermMonths(d.getTermMonths());
        c.setStatus(d.getStatus());
        c.setCreatedAt(d.getCreatedAt());
        return c;
    }

    private static CreditDocument toDoc(Credit c) {
        CreditDocument d = new CreditDocument();
        d.setId(c.getId());
        d.setCustomerId(c.getCustomerId());
        d.setCustomerType(c.getCustomerType());
        d.setPrincipal(c.getPrincipal());
        d.setOutstanding(c.getOutstanding());
        d.setRate(c.getRate());
        d.setTermMonths(c.getTermMonths());
        d.setStatus(c.getStatus());
        d.setCreatedAt(c.getCreatedAt());
        return d;
    }

    @Override public Mono<Credit> save(Credit credit) {
        return repo.save(toDoc(credit)).map(CreditRepositoryAdapter::toDomain);
    }

    @Override public Mono<Credit> findById(String id) {
        return repo.findById(id).map(CreditRepositoryAdapter::toDomain);
    }

    @Override public Flux<Credit> findByCustomerId(String customerId) {
        return repo.findByCustomerId(customerId).map(CreditRepositoryAdapter::toDomain);
    }

    @Override public Mono<Boolean> existsActiveForPersonal(String customerId) {
        // Idealmente confiamos en tu índice parcial único; esto es defensa adicional:
        return repo.existsByCustomerIdAndCustomerTypeAndStatus(
                customerId, CustomerType.PERSONAL.name(), CreditStatus.ACTIVE.name()
        );
    }

    @Override public Mono<Credit> changeStatus(String id, CreditStatus status) {
        return repo.findById(id)
                .flatMap(d -> { d.setStatus(status); return repo.save(d); })
                .map(CreditRepositoryAdapter::toDomain);
    }
}
