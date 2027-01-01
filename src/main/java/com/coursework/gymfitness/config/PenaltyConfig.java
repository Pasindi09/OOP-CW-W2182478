package com.coursework.gymfitness.config;

import com.coursework.gymfitness.rule.PenaltyRule;
import com.coursework.gymfitness.rule.StandardPenaltyRule;
import com.coursework.gymfitness.rule.NoShowPenaltyRule;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PenaltyConfig {

    // Selects the penalty rule based on application.properties.
    @Bean
    public PenaltyRule penaltyRule(
            @Value("${booking.penalty.rule}") String rule,
            @Value("${booking.penalty.amount}") double amount) {

        if ("no-show".equalsIgnoreCase(rule)) {
            return new NoShowPenaltyRule(amount);
        }

        if ("standard".equalsIgnoreCase(rule)) {
            return new StandardPenaltyRule();
        }

        throw new IllegalArgumentException("Unknown penalty rule: " + rule);
    }
}