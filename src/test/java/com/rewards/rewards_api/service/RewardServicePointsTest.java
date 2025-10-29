package com.rewards.rewards_api.service;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RewardServicePointsTest {
    private final RewardService service = new RewardService(null);

    @Test
    void test_noPointsUnder50() {
        assertEquals(0, service.calculatePoints(new BigDecimal("49")));
    }

    @Test
    void test_between50And100() {
        assertEquals(50, service.calculatePoints(new BigDecimal("100")));
    }

    @Test
    void test_over100() {
        assertEquals(90, service.calculatePoints(new BigDecimal("120")));
    }

    @Test
    void test_largePurchase() {
        assertEquals(250, service.calculatePoints(new BigDecimal("200")));
    }
}
