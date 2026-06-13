package com.mintyn.interview.mvcmigrate.data;

import lombok.Data;

import java.math.BigDecimal;

/**
 * Created by jnwanya on
 * Sat, 13 Jun, 2026
 */
@Data
public class CreateOrderRequest {
    private String customerId;
    private BigDecimal amount;
}
