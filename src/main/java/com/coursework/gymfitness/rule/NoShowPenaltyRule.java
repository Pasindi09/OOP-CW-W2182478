package com.coursework.gymfitness.rule;

public class NoShowPenaltyRule implements PenaltyRule {

    private final double penaltyAmount;

    public NoShowPenaltyRule(double penaltyAmount) {
        this.penaltyAmount = penaltyAmount;
    }

    // Returns the configured penalty amount for a no-show booking.
    @Override
    public double calculatePenalty() {
        return penaltyAmount;
    }

}
