// infrastructure/out/persistence/repository/CreditPaymentMongoRepository.java
package com.bootcamp.bank_credit.infrastructure.out.persistence.repository;

import com.bootcamp.bank_credit.infrastructure.out.persistence.document.CreditPaymentDocument;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import reactor.core.publisher.Flux;

public interface CreditPaymentRepository extends ReactiveMongoRepository<CreditPaymentDocument, String> {
    Flux<CreditPaymentDocument> findByCreditIdOrderByTimestampDesc(String creditId);
}
