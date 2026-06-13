package com.mintyn.interview.mvcmigrate;

import com.mintyn.interview.mvcmigrate.data.PaymentRequest;
import com.mintyn.interview.mvcmigrate.data.PaymentResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;

/**
 * Created by jnwanya on
 * Sat, 13 Jun, 2026
 */
@Component
public class PaymentClient {

    private final RestTemplate restTemplate;

    public PaymentClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public PaymentResponse charge(String customerId, BigDecimal amount) {
        PaymentRequest request = new PaymentRequest(customerId, amount);
        return restTemplate.postForObject(
                "http://payment-service/api/payments",
                request,
                PaymentResponse.class
        );
    }
}
