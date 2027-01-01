package com.coursework.gymfitness.service;

import com.coursework.gymfitness.model.Trainer;
import com.coursework.gymfitness.model.FitnessClass;
import com.coursework.gymfitness.repository.TrainerRepository;
import com.coursework.gymfitness.repository.FitnessClassRepository;
import com.coursework.gymfitness.exception.ResourceNotFoundException;
import com.coursework.gymfitness.exception.BadRequestException;
import com.coursework.gymfitness.exception.ConflictException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TrainerServiceTest {

    @Mock
    private TrainerRepository trainerRepository;

    @Mock
    private FitnessClassRepository fitnessClassRepository;

    @InjectMocks
    private TrainerService trainerService;

    @Test
    void testGetMissingTrainer() {

        when(trainerRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> trainerService.getTrainerById(99L));
    }

    @Test
    void testInvalidSpecialization() {

        Trainer trainer = new Trainer(
                6L, "David", "david@example.com", "");

        assertThrows(BadRequestException.class,
                () -> trainerService.createTrainer(trainer));

        verify(trainerRepository, never()).save(any(Trainer.class));
    }

    @Test
    void testDeleteAssignedTrainer() {

        Trainer trainer = new Trainer(
                1L, "David", "david@example.com", "Yoga");

        FitnessClass fitnessClass = new FitnessClass(
                1L, "Yoga", 20,
                LocalDateTime.now().plusDays(1), trainer);

        when(trainerRepository.findById(1L))
                .thenReturn(Optional.of(trainer));

        when(fitnessClassRepository.findAll())
                .thenReturn(List.of(fitnessClass));

        assertThrows(ConflictException.class,
                () -> trainerService.deleteTrainer(1L));

        verify(trainerRepository, never()).deleteById(1L);
    }
}