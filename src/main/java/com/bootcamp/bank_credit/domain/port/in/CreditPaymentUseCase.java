// domain/port/in/CreditPaymentUseCase.java
package com.bootcamp.bank_credit.domain.port.in;

import com.bootcamp.bank_credit.domain.model.CreditPayment;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface CreditPaymentUseCase {
    Mono<CreditPayment> add(CreditPayment payment);  // setea timestamp
    Flux<CreditPayment> listByCredit(String creditId);
}
