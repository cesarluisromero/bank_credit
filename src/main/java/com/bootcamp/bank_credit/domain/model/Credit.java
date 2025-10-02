// domain/model/Credit.java
package com.bootcamp.bank_credit.domain.model;

import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;

@Data
public class Credit {
    private String id;
    private String customerId;
    private CustomerType customerType;
    private BigDecimal principal;     // monto otorgado
    private BigDecimal outstanding;   // saldo pendiente
    private double rate;              // EA o nominal (defínelo en doc)
    private int termMonths;
    private CreditStatus status;
    private Instant createdAt;
}
