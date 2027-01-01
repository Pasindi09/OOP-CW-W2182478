package com.coursework.gymfitness.model;

import java.time.LocalDateTime;

public class ClassBooking {

    private Long id;
    private Member member;
    private FitnessClass fitnessClass;
    private LocalDateTime bookingTime;
    private double penalty;
    private BookingStatus status;
    private double potentialNoShowPenalty;

public ClassBooking(){
}

    public ClassBooking(Long id, Member member, FitnessClass fitnessClass, LocalDateTime bookingTime, double penalty, BookingStatus status) {
        this.id = id;
        this.member = member;
        this.fitnessClass = fitnessClass;
        this.bookingTime = bookingTime;
        this.penalty = penalty;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Member getMember() {
        return member;
    }

    public void setMember(Member member) {
        this.member = member;
    }

    public FitnessClass getFitnessClass() {
        return fitnessClass;
    }

    public void setFitnessClass(FitnessClass fitnessClass) {
        this.fitnessClass = fitnessClass;
    }

    public LocalDateTime getBookingTime() {
        return bookingTime;
    }

    public void setBookingTime(LocalDateTime bookingTime) {
        this.bookingTime = bookingTime;
    }

    public double getPenalty() {
        return penalty;
    }

    public void setPenalty(double penalty) {
        this.penalty = penalty;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public void setStatus(BookingStatus status) {
        this.status = status;
    }

    public double getPotentialNoShowPenalty() {
        return potentialNoShowPenalty;
    }

    public void setPotentialNoShowPenalty(double potentialNoShowPenalty) {
        this.potentialNoShowPenalty = potentialNoShowPenalty;
    }


}
