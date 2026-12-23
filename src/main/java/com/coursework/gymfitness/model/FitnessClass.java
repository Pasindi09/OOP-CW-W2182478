package com.coursework.gymfitness.model;
import java.time.LocalDateTime;

public class FitnessClass {

    private Long id;
    private String name;
    private int capacity;
    private LocalDateTime startTime;
    private Trainer trainer;

    public FitnessClass(){
    }

    public FitnessClass(Long id,String name,int capacity,LocalDateTime startTime,Trainer trainer){
        this.id = id;
        this.name = name;
        this.capacity = capacity;
        this.startTime = startTime;
        this.trainer = trainer;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public Trainer getTrainer() {
        return trainer;
    }

    public void setTrainer(Trainer trainer) {
        this.trainer = trainer;
    }
}