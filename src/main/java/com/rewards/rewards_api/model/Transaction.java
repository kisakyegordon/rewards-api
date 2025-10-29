package com.rewards.rewards_api.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public record Transaction(
        long id,
        String customerId,
        String customerName,
        BigDecimal amount,
        LocalDate date
) { }
