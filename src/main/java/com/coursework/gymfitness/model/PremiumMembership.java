package com.coursework.gymfitness.model;

public class PremiumMembership extends Membership  {

    public PremiumMembership(){
    }

    public PremiumMembership(String planName,double monthlyFee){
        super(planName,monthlyFee);
    }

    @Override
    public String membershipBenefits() {
        return "Gym access and personal training";
    }
}
