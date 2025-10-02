package com.bootcamp.bank_credit.infrastructure.in.web.mapper;

import com.bootcamp.bank_credit.domain.model.Credit;
import com.bootcamp.bank_credit.domain.model.CreditPayment;
import com.bootcamp.bank_credit.domain.model.CreditStatus;
import com.bootcamp.bank_credit.infrastructure.in.web.dto.CreditCreateRequestDTO;
import com.bootcamp.bank_credit.infrastructure.in.web.dto.CreditPaymentRequestDTO;
import com.bootcamp.bank_credit.infrastructure.in.web.dto.CreditPaymentResponseDTO;
import com.bootcamp.bank_credit.infrastructure.in.web.dto.CreditResponseDTO;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * Mapper manual (sin MapStruct). No requiere plugins ni processors.
 * Mantiene el mismo patrón que usaste en otros microservicios.
 */
@Component
public class CreditMapper {

    // ---------- Credit ----------

    /** DTO -> Dominio (crear crédito).
     *  - status inicial ACTIVE (createdAt lo fija el servicio)
     *  - si outstanding viene null, se asume igual a principal
     */
    public Credit toDomain(CreditCreateRequestDTO req) {
        if (req == null) return null;
        Credit c = new Credit();
        c.setCustomerId(trim(req.getCustomerId()));
        c.setCustomerType(req.getCustomerType());
        c.setPrincipal(req.getPrincipal());
        c.setOutstanding(defaultOutstanding(req.getOutstanding(), req.getPrincipal()));
        c.setRate(req.getRate());
        c.setTermMonths(req.getTermMonths());
        c.setStatus(CreditStatus.ACTIVE);
        // createdAt lo setea el servicio en create()
        return c;
    }

    /** Dominio -> DTO respuesta */
    public CreditResponseDTO toResponse(Credit credit) {
        if (credit == null) return null;
        CreditResponseDTO dto = new CreditResponseDTO();
        dto.setId(credit.getId());
        dto.setCustomerId(credit.getCustomerId());
        dto.setCustomerType(credit.getCustomerType());
        dto.setPrincipal(credit.getPrincipal());
        dto.setOutstanding(credit.getOutstanding());
        dto.setRate(credit.getRate());
        dto.setTermMonths(credit.getTermMonths());
        dto.setStatus(credit.getStatus());
        dto.setCreatedAt(credit.getCreatedAt());
        return dto;
    }

    // ---------- CreditPayment ----------

    /** DTO -> Dominio (registrar pago).
     *  - timestamp lo fija el servicio en add()
     */
    public CreditPayment toDomain(CreditPaymentRequestDTO req) {
        if (req == null) return null;
        CreditPayment p = new CreditPayment();
        p.setCreditId(trim(req.getCreditId()));
        p.setAmount(req.getAmount());
        p.setDescription(trim(req.getDescription()));
        return p;
    }

    /** Dominio -> DTO respuesta pago */
    public CreditPaymentResponseDTO toResponse(CreditPayment payment) {
        if (payment == null) return null;
        CreditPaymentResponseDTO dto = new CreditPaymentResponseDTO();
        dto.setId(payment.getId());
        dto.setCreditId(payment.getCreditId());
        dto.setAmount(payment.getAmount());
        dto.setTimestamp(payment.getTimestamp());
        dto.setDescription(payment.getDescription());
        return dto;
    }

    // ---------- utils ----------
    private static String trim(String s) {
        if (s == null) return null;
        String t = s.trim();
        return t.isEmpty() ? null : t;
    }

    private static BigDecimal defaultOutstanding(BigDecimal outstanding, BigDecimal principal) {
        return (outstanding != null) ? outstanding : principal;
    }
}
