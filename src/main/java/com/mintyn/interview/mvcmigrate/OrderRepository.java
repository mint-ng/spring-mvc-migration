package com.mintyn.interview.mvcmigrate;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Created by jnwanya on
 * Sat, 13 Jun, 2026
 */
public interface OrderRepository extends JpaRepository<OrderEntity, Long> {
    List<OrderEntity> findByCustomerId(String customerId);
}
