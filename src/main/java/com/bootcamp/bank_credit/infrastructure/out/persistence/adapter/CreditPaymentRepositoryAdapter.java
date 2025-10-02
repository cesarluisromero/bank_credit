// infrastructure/out/persistence/adapter/CreditPaymentRepositoryAdapter.java
package com.bootcamp.bank_credit.infrastructure.out.persistence.adapter;

import com.bootcamp.bank_credit.domain.model.CreditPayment;
import com.bootcamp.bank_credit.domain.port.out.CreditPaymentRepositoryPort;
import com.bootcamp.bank_credit.infrastructure.out.persistence.document.CreditPaymentDocument;
import com.bootcamp.bank_credit.infrastructure.out.persistence.repository.CreditPaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class CreditPaymentRepositoryAdapter implements CreditPaymentRepositoryPort {

    private final CreditPaymentRepository repo;

    private static CreditPayment toDomain(CreditPaymentDocument d) {
        CreditPayment p = new CreditPayment();
        p.setId(d.getId());
        p.setCreditId(d.getCreditId());
        p.setAmount(d.getAmount());
        p.setTimestamp(d.getTimestamp());
        p.setDescription(d.getDescription());
        return p;
    }

    private static CreditPaymentDocument toDoc(CreditPayment p) {
        CreditPaymentDocument d = new CreditPaymentDocument();
        d.setId(p.getId());
        d.setCreditId(p.getCreditId());
        d.setAmount(p.getAmount());
        d.setTimestamp(p.getTimestamp());
        d.setDescription(p.getDescription());
        return d;
    }

    @Override public Mono<CreditPayment> save(CreditPayment payment) {
        return repo.save(toDoc(payment)).map(CreditPaymentRepositoryAdapter::toDomain);
    }

    @Override public Flux<CreditPayment> findByCreditId(String creditId) {
        return repo.findByCreditIdOrderByTimestampDesc(creditId)
                .map(CreditPaymentRepositoryAdapter::toDomain);
    }
}
