package com.rewards.rewards_api.model;

import java.util.Map;

public record RewardSummary(
        String customerId,
        String customerName,
        Map<String, Integer> monthlyPoints,
        int totalPoints
) {}
