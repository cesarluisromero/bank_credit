// infrastructure/out/persistence/repository/CreditMongoRepository.java
package com.bootcamp.bank_credit.infrastructure.out.persistence.repository;

import com.bootcamp.bank_credit.infrastructure.out.persistence.document.CreditDocument;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface CreditRepository extends ReactiveMongoRepository<CreditDocument, String> {
    Flux<CreditDocument> findByCustomerId(String customerId);

    // para validar regla de unicidad (por si falla el índice parcial) desde app:
    Mono<Boolean> existsByCustomerIdAndCustomerTypeAndStatus(
            String customerId, String customerType, String status
    );
}
