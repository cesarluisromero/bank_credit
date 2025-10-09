// application/CreditServiceImpl.java
package com.bootcamp.bank_credit.application;

import com.bootcamp.bank_credit.domain.exception.BusinessException;
import com.bootcamp.bank_credit.domain.model.*;
import com.bootcamp.bank_credit.domain.port.in.CreditUseCase;
import com.bootcamp.bank_credit.domain.port.out.CreditRepositoryPort;
import com.bootcamp.bank_credit.infrastructure.out.client.CustomerClient;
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
    private final CustomerClient customerClient;

    @Override
    public Mono<Credit> create(Credit c) {
        return Mono.justOrEmpty(c)
                .switchIfEmpty(Mono.error(new BusinessException("Body requerido")))
                .filter(cr -> cr.getCustomerId() != null && !cr.getCustomerId().isBlank())
                .switchIfEmpty(Mono.error(new BusinessException("customerId requerido")))
                // 1) Verifica que el cliente exista en el MS customer
                .flatMap(cr ->
                        customerClient.findByDocument(cr.getCustomerId())
                                .thenReturn(cr) // si existe seguimos
                )
                // 2) Defaults
                .map(this::applyDefaults)
                // 3) Reglas de negocio (PERSONAL solo 1 crédito ACTIVE)
                .flatMap(this::validateBusinessRules)
                // 4) Persistencia
                .flatMap(repo::save);
    }

    private Credit applyDefaults(Credit c) {
        if (c.getStatus() == null) c.setStatus(CreditStatus.ACTIVE);
        if (c.getOutstanding() == null) c.setOutstanding(c.getPrincipal());
        c.setCreatedAt(Instant.now());
        return c;
    }

    private Mono<Credit> validateBusinessRules(Credit c) {
        if (c.getCustomerType() == CustomerType.PERSONAL) {
            return repo.existsActiveForPersonal(c.getCustomerId())
                    .flatMap(exists -> exists
                            ? Mono.error(new BusinessException("Cliente PERSONAL ya posee un crédito ACTIVE"))
                            : Mono.just(c));
        }
        return Mono.just(c); // ENTERPRISE sin restricción de cantidad
    }

    @Override public Mono<Credit> getById(String id) { return repo.findById(id); }
    @Override public Flux<Credit> getByCustomer(String customerId) { return repo.findByCustomerId(customerId); }

    @Override
    public Mono<Credit> close(String id) {
        return repo.findById(id)
                .switchIfEmpty(Mono.error(new BusinessException("Crédito no existe")))
                .flatMap(cr -> (cr.getOutstanding() != null && cr.getOutstanding().signum() == 0)
                        ? repo.changeStatus(id, CreditStatus.CLOSED)
                        : Mono.error(new BusinessException("No puede cerrarse: outstanding > 0")));
    }

    @Override
    public Mono<Credit> cancel(String id) {
        return repo.changeStatus(id, CreditStatus.CANCELLED);
    }
}
