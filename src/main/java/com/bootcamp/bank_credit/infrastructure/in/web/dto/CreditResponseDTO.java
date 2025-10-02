// infrastructure/in/web/dto/CreditResponse.java
package com.bootcamp.bank_credit.infrastructure.in.web.dto;

import com.bootcamp.bank_credit.domain.model.CreditStatus;
import com.bootcamp.bank_credit.domain.model.CustomerType;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;

@Data
public class CreditResponseDTO {
    private String id;
    private String customerId;
    private CustomerType customerType;
    private BigDecimal principal;
    private BigDecimal outstanding;
    private double rate;
    private int termMonths;
    private CreditStatus status;
    private Instant createdAt;
}
