package com.bootcamp.bank_credit.domain.port.out;

import com.bootcamp.bank_credit.domain.model.CreditPayment;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface CreditPaymentRepositoryPort {
    Mono<CreditPayment> save(CreditPayment payment);
    Flux<CreditPayment> findByCreditId(String creditId);
}
