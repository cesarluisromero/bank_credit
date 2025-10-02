// domain/port/out/CreditRepositoryPort.java
package com.bootcamp.bank_credit.domain.port.out;

import com.bootcamp.bank_credit.domain.model.Credit;
import com.bootcamp.bank_credit.domain.model.CreditStatus;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface CreditRepositoryPort {
    Mono<Credit> save(Credit credit);
    Mono<Credit> findById(String id);
    Flux<Credit> findByCustomerId(String customerId);
    Mono<Boolean> existsActiveForPersonal(String customerId); // regla única
    Mono<Credit> changeStatus(String id, CreditStatus status);
}
