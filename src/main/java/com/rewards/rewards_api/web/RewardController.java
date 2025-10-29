package com.rewards.rewards_api.web;

import com.rewards.rewards_api.model.RewardSummary;
import com.rewards.rewards_api.service.RewardService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/rewards")
public class RewardController {
    private final RewardService service;

    public RewardController(RewardService service) {
        this.service = service;
    }

    @GetMapping
    public List<RewardSummary> getAll() {
        return service.summarizeAll();
    }

    @GetMapping("/{customerId}")
    public ResponseEntity<RewardSummary> getOne(@PathVariable String customerId) {
        return service.summarizeOne(customerId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
