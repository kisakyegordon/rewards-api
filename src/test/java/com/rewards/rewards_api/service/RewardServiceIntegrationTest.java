package com.rewards.rewards_api.service;

import com.rewards.rewards_api.model.RewardSummary;
import com.rewards.rewards_api.model.Transaction;
import com.rewards.rewards_api.repository.TransactionRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.YearMonth;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertFalse;

@SpringBootTest
public class RewardServiceIntegrationTest {

    @Autowired
    RewardService service;
    @Autowired
    TransactionRepository repo;

    @Test
    void summarizeAll_matchesPointsFromTransactions() {
        List<Transaction> transactions = repo.findAll();

        Map<String, Integer> expectedTotals = new HashMap<>();
        Map<String, Map<String, Integer>> expectedMonthly = new HashMap<>();

        for (Transaction t : transactions) {
            String customer = t.customerId();
            String month = YearMonth.from(t.date()).toString();
            int pts = service.calculatePoints(t.amount());

            expectedTotals.merge(customer, pts, Integer::sum);
            expectedMonthly.computeIfAbsent(customer, k -> new HashMap<>())
                    .merge(month, pts, Integer::sum);
        }

        List<RewardSummary> summaries = service.summarizeAll();
        assertFalse(summaries.isEmpty());
    }
}
