package com.rewards.rewards_api.service;

import com.rewards.rewards_api.model.RewardSummary;
import com.rewards.rewards_api.model.Transaction;
import com.rewards.rewards_api.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class RewardService {
    private final TransactionRepository repo;

    public RewardService(TransactionRepository repo) {
        this.repo = repo;
    }

    public int calculatePoints(BigDecimal amount) {
        int dollars = amount.setScale(0, BigDecimal.ROUND_DOWN).intValue();
        int over100 = Math.max(0, dollars - 100);
        int from50to100 = Math.max(0, Math.min(dollars, 100) - 50);
        return over100 * 2 + from50to100;
    }

    public List<RewardSummary> summarizeAll() {
        var transactions = repo.findAll();

        // grouping by customer
        Map<String, List<Transaction>> byCustomerId = transactions.stream()
                .collect(Collectors.groupingBy(Transaction::customerId));

        List<RewardSummary> out = new ArrayList<>();
        for (var entry : byCustomerId.entrySet()) {
            String customerId = entry.getKey();
            List<Transaction> customerTransactions = entry.getValue();
            String customerName = customerTransactions.get(0).customerName();

            // points for each month
            Map<String, Integer> perMonth = new TreeMap<>();
            int total = 0;

            for (Transaction t : customerTransactions) {
                String ym = YearMonth.from(t.date()).toString();
                int pts = calculatePoints(t.amount());
                perMonth.merge(ym, pts, Integer::sum);
                total += pts;
            }

            out.add(new RewardSummary(customerId, customerName, perMonth, total));
        }

        // sort by name
        out.sort(Comparator.comparing(RewardSummary::customerName));
        return out;
    }

    public Optional<RewardSummary> summarizeOne(String customerId) {
        return summarizeAll().stream()
                .filter(s -> s.customerId().equalsIgnoreCase(customerId))
                .findFirst();
    }
}

