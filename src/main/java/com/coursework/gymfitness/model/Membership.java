package com.coursework.gymfitness.model;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use =JsonTypeInfo.Id.NAME,property="type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = BasicMembership.class,name = "BASIC"),
        @JsonSubTypes.Type(value = PremiumMembership.class,name = "PREMIUM"),
        @JsonSubTypes.Type(value = StudentMembership.class,name = "STUDENT"),
})

public abstract class Membership {

    private String planName;
    private double monthlyFee;

public Membership(){
    //We use a no-argument constructor to allow Jackson to create an object without passing any arguments and then populate its fields from the incoming JSON.
}

public Membership(String planName,double monthlyFee){
    this.planName = planName;
    this.monthlyFee = monthlyFee;
}

    public String getPlanName() {
        return planName;
    }

    public void setPlanName(String planName) {
        this.planName = planName;
    }

    public double getMonthlyFee() {
        return monthlyFee;
    }

    public void setMonthlyFee(double monthlyFee) {
        this.monthlyFee = monthlyFee;
    }

    public abstract String membershipBenefits();
}
