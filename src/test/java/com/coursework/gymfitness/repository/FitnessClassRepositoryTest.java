package com.coursework.gymfitness.repository;

import com.coursework.gymfitness.model.FitnessClass;
import com.coursework.gymfitness.model.Trainer;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FitnessClassRepositoryTest {

    @Test
    void testSaveFitnessClass(){
        FitnessClassRepository repository = new InMemoryFitnessClassRepository();

        Trainer trainer = new Trainer(1L,"David","david@example.com","Yoga");
        LocalDateTime startTime = LocalDateTime.of(2026, 12, 28, 10, 30);
        FitnessClass fitnessClass = new FitnessClass(1L,"Yoga",20,startTime,trainer);

        FitnessClass savedFitnessClass = repository.save(fitnessClass);
        assertEquals(fitnessClass, savedFitnessClass);
        assertEquals(fitnessClass, repository.findById(1L).orElseThrow());
    }

    @Test
    void testFindMissingFitnessClass(){
        FitnessClassRepository repository = new InMemoryFitnessClassRepository();
        assertTrue(repository.findById(99L).isEmpty());
    }

    @Test
    void testFindAllFitnessClasses(){
        FitnessClassRepository repository = new InMemoryFitnessClassRepository();

        LocalDateTime startTime1 = LocalDateTime.of(2026, 12, 28, 10, 30);
        LocalDateTime startTime2 = LocalDateTime.of(2026, 12, 29, 14, 0);
        Trainer trainer1 = new Trainer(1L, "David", "david@example.com", "Yoga");
        Trainer trainer2 = new Trainer(2L, "Sarah", "sarah@example.com", "Boxing");
        FitnessClass fitnessClass1 = new FitnessClass(1L, "Yoga", 20, startTime1, trainer1);
        FitnessClass fitnessClass2 = new FitnessClass(2L, "Boxing", 15, startTime2, trainer2);

        repository.save(fitnessClass1);
        repository.save(fitnessClass2);

        assertEquals(2, repository.findAll().size());
    }

    @Test
    void testUpdateFitnessClass(){
        FitnessClassRepository repository = new InMemoryFitnessClassRepository();

        LocalDateTime startTime1 = LocalDateTime.of(2026, 12, 28, 10, 30);
        Trainer trainer1 = new Trainer(1L, "David", "david@example.com", "Yoga");

        FitnessClass fitnessClass1 = new FitnessClass(1L, "Yoga", 20, startTime1, trainer1);
        FitnessClass updatedClass = new FitnessClass(1L, "Yoga", 30, startTime1, trainer1);

        repository.save(fitnessClass1);
        repository.save(updatedClass);

        assertEquals(30, repository.findById(1L).orElseThrow().getCapacity());
        assertEquals(1, repository.findAll().size());
    }

    @Test
    void testDeleteFitnessClass(){
        FitnessClassRepository repository = new InMemoryFitnessClassRepository();

        LocalDateTime startTime1 = LocalDateTime.of(2026, 12, 28, 10, 30);
        Trainer trainer1 = new Trainer(1L, "David", "david@example.com", "Yoga");
        FitnessClass fitnessClass1 = new FitnessClass(1L, "Yoga", 20, startTime1, trainer1);

        repository.save(fitnessClass1);
        repository.deleteById(1L);

        assertTrue(repository.findById(1L).isEmpty());
        assertEquals(0, repository.findAll().size());
    }
}
