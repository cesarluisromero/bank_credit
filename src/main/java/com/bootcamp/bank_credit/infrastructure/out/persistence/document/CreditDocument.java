// infrastructure/out/persistence/document/CreditDocument.java
package com.bootcamp.bank_credit.infrastructure.out.persistence.document;

import com.bootcamp.bank_credit.domain.model.CreditStatus;
import com.bootcamp.bank_credit.domain.model.CustomerType;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.Instant;

@Data
@Document("credits")
public class CreditDocument {
    @Id private String id;
    private String customerId;
    private CustomerType customerType;
    private BigDecimal principal;
    private BigDecimal outstanding;
    private double rate;
    private int termMonths;
    private CreditStatus status;
    private Instant createdAt;

}
