package com.mintyn.interview.mvcmigrate.data;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

/**
 * Created by jnwanya on
 * Sat, 13 Jun, 2026
 */
@Data
@AllArgsConstructor
public class PaymentRequest {
    private String customerId;
    private BigDecimal amount;
}
