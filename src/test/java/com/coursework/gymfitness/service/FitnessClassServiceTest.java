package com.coursework.gymfitness.service;

import com.coursework.gymfitness.model.*;
import com.coursework.gymfitness.repository.FitnessClassRepository;
import com.coursework.gymfitness.repository.TrainerRepository;
import com.coursework.gymfitness.repository.ClassBookingRepository;
import com.coursework.gymfitness.exception.BadRequestException;
import com.coursework.gymfitness.exception.ResourceNotFoundException;
import com.coursework.gymfitness.exception.ConflictException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class FitnessClassServiceTest {

    @Mock
    private FitnessClassRepository fitnessClassRepository;

    @Mock
    private TrainerRepository trainerRepository;

    @Mock
    private ClassBookingRepository classBookingRepository;

    @InjectMocks
    private FitnessClassService fitnessClassService;

    @Test
    void testInvalidCapacity() {

        Trainer trainer = new Trainer(
                1L, "David", "david@example.com", "Yoga");

        FitnessClass fitnessClass = new FitnessClass(
                6L, "Yoga", -5,
                LocalDateTime.now().plusDays(1), trainer);

        assertThrows(BadRequestException.class,
                () -> fitnessClassService.createFitnessClass(fitnessClass));

        verify(fitnessClassRepository, never())
                .save(any(FitnessClass.class));
    }

    @Test
    void testMissingAssignedTrainer() {

        Trainer trainer = new Trainer(
                99L, "David", "david@example.com", "Yoga");

        FitnessClass fitnessClass = new FitnessClass(
                6L, "Yoga", 20,
                LocalDateTime.now().plusDays(1), trainer);

        when(fitnessClassRepository.findById(6L))
                .thenReturn(Optional.empty());

        when(trainerRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> fitnessClassService.createFitnessClass(fitnessClass));

        verify(fitnessClassRepository, never())
                .save(any(FitnessClass.class));
    }

    @Test
    // Verifies that class capacity cannot be reduced below the number of active bookings.
    void testReduceCapacityBelowActiveBookings() {

        Trainer trainer = new Trainer(
                1L, "David", "david@example.com", "Yoga");

        LocalDateTime startTime = LocalDateTime.now().plusDays(1);

        FitnessClass existingClass = new FitnessClass(
                1L, "Yoga", 20, startTime, trainer);

        FitnessClass updatedClass = new FitnessClass(
                1L, "Yoga", 1, startTime, trainer);

        Member member1 = new Member(
                1L, "Alex", "alex@example.com",
                new BasicMembership("Basic", 3000));

        Member member2 = new Member(
                2L, "Sarah", "sarah@example.com",
                new BasicMembership("Basic", 3000));

        ClassBooking booking1 = new ClassBooking(
                1L, member1, existingClass,
                LocalDateTime.now(), 0.0, BookingStatus.BOOKED);

        ClassBooking booking2 = new ClassBooking(
                2L, member2, existingClass,
                LocalDateTime.now(), 0.0, BookingStatus.BOOKED);

        when(fitnessClassRepository.findById(1L))
                .thenReturn(Optional.of(existingClass));

        when(trainerRepository.findById(1L))
                .thenReturn(Optional.of(trainer));

        when(classBookingRepository.findAll())
                .thenReturn(List.of(booking1, booking2));

        assertThrows(ConflictException.class,
                () -> fitnessClassService.updateFitnessClass(1L, updatedClass));

        assertEquals(20, existingClass.getCapacity());

        // Ensures invalid changes are never saved to the repository.
        verify(fitnessClassRepository, never())
                .save(any(FitnessClass.class));
    }

    @Test
    void testDeleteClassWithExistingBookings() {

        Trainer trainer = new Trainer(
                1L, "David", "david@example.com", "Yoga");

        FitnessClass fitnessClass = new FitnessClass(
                1L, "Yoga", 20,
                LocalDateTime.now().plusDays(1), trainer);

        Member member = new Member(
                1L, "Alex", "alex@example.com",
                new BasicMembership("Basic", 3000));

        ClassBooking booking = new ClassBooking(
                1L, member, fitnessClass,
                LocalDateTime.now(), 0.0, BookingStatus.BOOKED);

        when(fitnessClassRepository.findById(1L))
                .thenReturn(Optional.of(fitnessClass));

        when(classBookingRepository.findAll())
                .thenReturn(List.of(booking));

        assertThrows(ConflictException.class,
                () -> fitnessClassService.deleteFitnessClass(1L));

        verify(fitnessClassRepository, never()).deleteById(1L);
    }
}