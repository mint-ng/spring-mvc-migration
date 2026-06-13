package com.mintyn.interview.mvcmigrate.exceptions;

/**
 * Created by jnwanya on
 * Sat, 13 Jun, 2026
 */
public class OrderNotFoundException extends RuntimeException {
    public OrderNotFoundException(String message) {
        super(message);
    }
}
