package com.coursework.gymfitness.model;

public class BasicMembership extends Membership {

    public BasicMembership(){
    }

    public BasicMembership(String planName,double monthlyFee){
        super(planName,monthlyFee);
    }

    @Override
    public String membershipBenefits() {
        return "Standard gym aceess";
    }



}
