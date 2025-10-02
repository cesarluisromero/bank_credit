// infrastructure/in/web/controller/CreditPaymentController.java
package com.bootcamp.bank_credit.infrastructure.in.web.controller;

import com.bootcamp.bank_credit.domain.port.in.CreditPaymentUseCase;
import com.bootcamp.bank_credit.infrastructure.in.web.dto.CreditPaymentRequestDTO;
import com.bootcamp.bank_credit.infrastructure.in.web.dto.CreditPaymentResponseDTO;
import com.bootcamp.bank_credit.infrastructure.in.web.mapper.CreditMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/credit-payment", produces = MediaType.APPLICATION_JSON_VALUE)
public class CreditPaymentController {

    private final CreditPaymentUseCase useCase;
    private final CreditMapper mapper;

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public Mono<CreditPaymentResponseDTO> add(@Valid @RequestBody CreditPaymentRequestDTO req) {
        return useCase.add(mapper.toDomain(req)).map(mapper::toResponse);
    }

    @GetMapping("/{creditId}")
    public Flux<CreditPaymentResponseDTO> list(@PathVariable String creditId) {
        return useCase.listByCredit(creditId).map(mapper::toResponse);
    }
}
