// infrastructure/in/web/controller/CreditController.java
package com.bootcamp.bank_credit.infrastructure.in.web.controller;

import com.bootcamp.bank_credit.domain.port.in.CreditUseCase;
import com.bootcamp.bank_credit.infrastructure.in.web.dto.*;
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
@RequestMapping(value = "/credit", produces = MediaType.APPLICATION_JSON_VALUE)
public class CreditController {

    private final CreditUseCase useCase;
    private final CreditMapper mapper;

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public Mono<CreditResponseDTO> create(@Valid @RequestBody CreditCreateRequestDTO req) {
        return useCase.create(mapper.toDomain(req)).map(mapper::toResponse);
    }

    @GetMapping("/{id}")
    public Mono<CreditResponseDTO> getById(@PathVariable String id) {
        return useCase.getById(id).map(mapper::toResponse);
    }

    @GetMapping("/customer/{customerId}")
    public Flux<CreditResponseDTO> getByCustomer(@PathVariable String customerId) {
        return useCase.getByCustomer(customerId).map(mapper::toResponse);
    }

    @PutMapping("/{id}/close")
    public Mono<CreditResponseDTO> close(@PathVariable String id) {

        return useCase.close(id).map(mapper::toResponse);
    }

    @PutMapping("/{id}/cancel")
    public Mono<CreditResponseDTO> cancel(@PathVariable String id) {
        return useCase.cancel(id).map(mapper::toResponse);
    }
}
