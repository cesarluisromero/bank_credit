// domain/port/in/CreditUseCase.java
package com.bootcamp.bank_credit.domain.port.in;

import com.bootcamp.bank_credit.domain.model.Credit;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface CreditUseCase {
    Mono<Credit> create(Credit credit);
    Mono<Credit> getById(String id);
    Flux<Credit> getByCustomer(String customerId);
    Mono<Credit> close(String id);      // marca CLOSED si outstanding==0
    Mono<Credit> cancel(String id);     // marca CANCELLED
}
