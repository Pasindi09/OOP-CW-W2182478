package com.coursework.gymfitness.repository;

import com.coursework.gymfitness.model.BasicMembership;
import com.coursework.gymfitness.model.Member;
import com.coursework.gymfitness.model.Trainer;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TrainerRepositoryTest {

    @Test
    void testSaveTrainer(){
        TrainerRepository repository = new InMemoryTrainerRepository();
        Trainer trainer = new Trainer(1L,"David","david@example.com","Yoga");

        Trainer savedTrainer = repository.save(trainer);
        assertEquals(trainer, savedTrainer);
        assertEquals(trainer, repository.findById(1L).orElseThrow());
    }

    @Test
    void testFindMissingTrainer(){
        TrainerRepository repository = new InMemoryTrainerRepository();
        assertTrue(repository.findById(99L).isEmpty());
    }

    @Test
    void testFindAllTrainers(){
        TrainerRepository repository = new InMemoryTrainerRepository();
        Trainer trainer1 = new Trainer(4L,"David","david@example.com","Yoga");
        Trainer trainer2 = new Trainer(6L,"David","david@example.com","Yoga");

        repository.save(trainer1);
        repository.save(trainer2);

        assertEquals(2, repository.findAll().size());
    }

    @Test
    void testUpdateTrainer(){
        TrainerRepository repository = new InMemoryTrainerRepository();
        Trainer trainer1 = new Trainer(1L,"David","david@example.com","Yoga");
        Trainer trainer2 = new Trainer(1L,"Alex","alex@example.com","Yoga");

        repository.save(trainer1);
        repository.save(trainer2);

        assertEquals("Alex", repository.findById(1L).orElseThrow().getName());
        assertEquals(1, repository.findAll().size());
    }

    @Test
    void testDeleteTrainer(){
        TrainerRepository repository = new InMemoryTrainerRepository();
        Trainer trainer1 = new Trainer(1L,"David","david@example.com","Yoga");
        repository.save(trainer1);
        repository.deleteById(1L);

        assertTrue(repository.findById(1L).isEmpty());
        assertEquals(0, repository.findAll().size());
    }
}
