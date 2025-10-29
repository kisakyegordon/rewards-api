package com.rewards.rewards_api.repository;

import com.rewards.rewards_api.model.Transaction;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Repository
public class TransactionRepository {

    private static final List<Transaction> DATA = List.of(
            new Transaction(1,  "XZ9-ALP", "Nova Quill", new BigDecimal("134"), LocalDate.parse("2025-01-04")),
            new Transaction(2,  "XZ9-ALP", "Nova Quill", new BigDecimal("62"),  LocalDate.parse("2025-02-09")),
            new Transaction(3,  "XZ9-ALP", "Nova Quill", new BigDecimal("205"), LocalDate.parse("2025-03-15")),

            new Transaction(4,  "JK7-PMN", "Rafi Orbit", new BigDecimal("98"),  LocalDate.parse("2025-01-22")),
            new Transaction(5,  "JK7-PMN", "Rafi Orbit", new BigDecimal("155"), LocalDate.parse("2025-02-14")),
            new Transaction(6,  "JK7-PMN", "Rafi Orbit", new BigDecimal("289"), LocalDate.parse("2025-03-03")),

            new Transaction(7,  "B2V-LTQ", "Lina Drift", new BigDecimal("54"),  LocalDate.parse("2025-01-19")),
            new Transaction(8,  "B2V-LTQ", "Lina Drift", new BigDecimal("108"), LocalDate.parse("2025-02-24")),
            new Transaction(9,  "B2V-LTQ", "Lina Drift", new BigDecimal("347"), LocalDate.parse("2025-03-29")),

            new Transaction(10, "QF1-ZZQ", "Theo Rune",  new BigDecimal("79"),  LocalDate.parse("2025-01-11")),
            new Transaction(11, "QF1-ZZQ", "Theo Rune",  new BigDecimal("199"), LocalDate.parse("2025-02-18")),
            new Transaction(12, "QF1-ZZQ", "Theo Rune",  new BigDecimal("244"), LocalDate.parse("2025-03-10")),

            new Transaction(13, "NT5-HXY", "Mira Solace", new BigDecimal("122"), LocalDate.parse("2025-01-09")),
            new Transaction(14, "NT5-HXY", "Mira Solace", new BigDecimal("187"), LocalDate.parse("2025-02-05")),
            new Transaction(15, "NT5-HXY", "Mira Solace", new BigDecimal("92"),  LocalDate.parse("2025-03-16")),

            new Transaction(16, "VP3-KRG", "Orin Vale",   new BigDecimal("67"),  LocalDate.parse("2025-01-12")),
            new Transaction(17, "VP3-KRG", "Orin Vale",   new BigDecimal("152"), LocalDate.parse("2025-02-21")),
            new Transaction(18, "VP3-KRG", "Orin Vale",   new BigDecimal("260"), LocalDate.parse("2025-03-08")),

            new Transaction(19, "ZL8-TRQ", "Eira Lume",   new BigDecimal("110"), LocalDate.parse("2025-01-25")),
            new Transaction(20, "ZL8-TRQ", "Eira Lume",   new BigDecimal("59"),  LocalDate.parse("2025-02-19")),
            new Transaction(21, "ZL8-TRQ", "Eira Lume",   new BigDecimal("330"), LocalDate.parse("2025-03-13"))
    );

    public List<Transaction> findAll() {
        return DATA;
    }
}
