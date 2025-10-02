// infrastructure/in/web/dto/CreditPaymentRequest.java
package com.bootcamp.bank_credit.infrastructure.in.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CreditPaymentRequestDTO {
    @NotBlank private String creditId;
    @NotNull  @Positive private BigDecimal amount;
    private String description;
}
