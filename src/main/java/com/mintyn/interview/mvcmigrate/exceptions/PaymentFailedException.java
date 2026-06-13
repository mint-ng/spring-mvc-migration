package com.mintyn.interview.mvcmigrate.exceptions;

/**
 * Created by jnwanya on
 * Sat, 13 Jun, 2026
 */
public class PaymentFailedException extends RuntimeException {

    public PaymentFailedException(String message) {
        super(message);
    }
}
