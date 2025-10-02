// infrastructure/out/persistence/document/CreditPaymentDocument.java
package com.bootcamp.bank_credit.infrastructure.out.persistence.document;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.Instant;

@Data
@Document("credit_payments")
public class CreditPaymentDocument {
    @Id private String id;
    private String creditId;
    private BigDecimal amount;
    private Instant timestamp;
    private String description;
}
