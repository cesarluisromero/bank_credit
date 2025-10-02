// domain/model/CreditPayment.java
package com.bootcamp.bank_credit.domain.model;

import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;

@Data
public class CreditPayment {
    private String id;
    private String creditId;
    private BigDecimal amount;
    private Instant timestamp;
    private String description;
}
