// infrastructure/in/web/dto/CreditPaymentResponse.java
package com.bootcamp.bank_credit.infrastructure.in.web.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;

@Data
public class CreditPaymentResponseDTO {
    private String id;
    private String creditId;
    private BigDecimal amount;
    private Instant timestamp;
    private String description;
}
