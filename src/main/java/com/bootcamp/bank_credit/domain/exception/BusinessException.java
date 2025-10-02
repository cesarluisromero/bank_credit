// domain/exception/BusinessException.java
package com.bootcamp.bank_credit.domain.exception;
public class BusinessException extends RuntimeException {
    public BusinessException(String message) { super(message); }
}
