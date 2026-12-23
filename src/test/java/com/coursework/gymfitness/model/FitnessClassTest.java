package com.coursework.gymfitness.model;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FitnessClassTest {

    @Test
    void testFitnessClassDetails() {

        Trainer trainer = new Trainer(1L, "David", "david@example.com", "Yoga");
        LocalDateTime startTime = LocalDateTime.of(2026, 12, 28, 10, 30);

        FitnessClass fitnessClass = new FitnessClass(1L,"Yoga", 20,startTime,trainer);


        assertEquals("Yoga",fitnessClass.getName());
        assertEquals(1L,fitnessClass.getId());
        assertEquals(20,fitnessClass.getCapacity());
        assertEquals(startTime,fitnessClass.getStartTime());
        assertEquals(trainer,fitnessClass.getTrainer());


    }
}
