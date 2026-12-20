package com.coursework.gymfitness.model;

public class StudentMembership extends Membership  {

    public StudentMembership(){
    }

    public StudentMembership(String planName,double monthlyFee){
        super(planName,monthlyFee);
    }

    @Override
    public String membershipBenefits() {
        return "Gym access at a student rate";
    }
}
