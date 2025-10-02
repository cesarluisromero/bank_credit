// infrastructure/in/web/dto/CreditCreateRequest.java
package com.bootcamp.bank_credit.infrastructure.in.web.dto;

import com.bootcamp.bank_credit.domain.model.CustomerType;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CreditCreateRequestDTO {
    @NotBlank private String customerId;
    @NotNull  private CustomerType customerType;
    @NotNull  @Positive  private BigDecimal principal;
    @NotNull  @PositiveOrZero private BigDecimal outstanding; // puede venir; si no, se setea = principal
    @Positive  private double rate;
    @Min(1)   private int termMonths;
}
