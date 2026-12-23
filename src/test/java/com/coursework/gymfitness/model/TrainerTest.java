package com.coursework.gymfitness.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TrainerTest {

    @Test
    void testTrainerDetails() {

        Trainer trainer = new Trainer(1L,"David","david@example.com", "Yoga");

        assertEquals("David", trainer.getName());
        assertEquals(1L, trainer.getId());
        assertEquals("david@example.com",trainer.getEmail());
        assertEquals("Yoga", trainer.getSpecialization());

    }
}
