package com.coursework.gymfitness.service;

import com.coursework.gymfitness.model.*;
import com.coursework.gymfitness.repository.*;
import com.coursework.gymfitness.exception.BadRequestException;
import com.coursework.gymfitness.exception.ConflictException;
import com.coursework.gymfitness.rule.PenaltyRule;
import com.coursework.gymfitness.rule.NoShowPenaltyRule;
import com.coursework.gymfitness.rule.StandardPenaltyRule;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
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
public class ClassBookingServiceTest {

    @Mock
    private ClassBookingRepository classBookingRepository;

    @Mock
    private MemberRepository memberRepository;

    @Mock
    private FitnessClassRepository fitnessClassRepository;

    @Mock
    private PenaltyRule penaltyRule;

    @InjectMocks
    private ClassBookingService classBookingService;

    private Member member;
    private FitnessClass fitnessClass;
    private ClassBooking booking;

    @BeforeEach
    void setUp() {

        member = new Member(
                1L, "Alex", "alex@example.com",
                new BasicMembership("Basic", 3000));

        Trainer trainer = new Trainer(
                1L, "David", "david@example.com", "Yoga");

        fitnessClass = new FitnessClass(
                1L, "Yoga", 20,
                LocalDateTime.now().plusDays(1), trainer);

        booking = new ClassBooking(
                10L, member, fitnessClass,
                LocalDateTime.now(), 0.0, BookingStatus.BOOKED);
    }

    // Configures the repository lookups needed for booking creation.
    private void stubBookingLookups() {

        when(classBookingRepository.findById(10L))
                .thenReturn(Optional.empty());

        when(memberRepository.findById(1L))
                .thenReturn(Optional.of(member));

        when(fitnessClassRepository.findById(1L))
                .thenReturn(Optional.of(fitnessClass));
    }

    // Verifies successful booking creation and penalty calculation.
    @Test
    void testCreateBooking() {

        stubBookingLookups();

        when(classBookingRepository.findAll())
                .thenReturn(List.of());

        when(penaltyRule.calculatePenalty()).thenReturn(500.0);

        when(classBookingRepository.save(booking))
                .thenReturn(booking);

        ClassBooking result = classBookingService.createBooking(booking);

        assertEquals(BookingStatus.BOOKED, result.getStatus());
        assertEquals(0.0, result.getPenalty());
        assertEquals(500.0, result.getPotentialNoShowPenalty());

        verify(classBookingRepository).save(booking);
    }

    // Verifies that a member cannot book the same class twice.
    @Test
    void testDuplicateBooking() {

        stubBookingLookups();

        ClassBooking existingBooking = new ClassBooking(
                1L, member, fitnessClass,
                LocalDateTime.now(), 0.0, BookingStatus.BOOKED);

        when(classBookingRepository.findAll())
                .thenReturn(List.of(existingBooking));

        assertThrows(ConflictException.class,
                () -> classBookingService.createBooking(booking));

        verify(classBookingRepository, never())
                .save(any(ClassBooking.class));
    }

    // Verifies that a full fitness class rejects additional bookings.
    @Test
    void testClassCapacityExceeded() {

        fitnessClass.setCapacity(1);

        stubBookingLookups();

        Member anotherMember = new Member(
                2L, "Sarah", "sarah@example.com",
                new BasicMembership("Basic", 3000));

        ClassBooking existingBooking = new ClassBooking(
                1L, anotherMember, fitnessClass,
                LocalDateTime.now(), 0.0, BookingStatus.BOOKED);

        when(classBookingRepository.findAll())
                .thenReturn(List.of(existingBooking));

        assertThrows(ConflictException.class,
                () -> classBookingService.createBooking(booking));

        verify(classBookingRepository, never())
                .save(any(ClassBooking.class));
    }

    // Verifies that missing a class applies the calculated penalty.
    @Test
    void testMarkNoShow() {

        fitnessClass.setStartTime(LocalDateTime.now().minusDays(1));

        booking.setBookingTime(LocalDateTime.now().minusDays(2));
        booking.setPotentialNoShowPenalty(500.0);

        when(classBookingRepository.findById(10L))
                .thenReturn(Optional.of(booking));

        when(classBookingRepository.save(booking))
                .thenReturn(booking);

        ClassBooking result = classBookingService.markNoShow(10L);

        assertEquals(BookingStatus.NO_SHOW, result.getStatus());
        assertEquals(500.0, result.getPenalty());

        verify(classBookingRepository).save(booking);
    }

    // Prevents applying a penalty before the scheduled class begins.
    @Test
    void testNoShowBeforeClassStarts() {

        when(classBookingRepository.findById(10L))
                .thenReturn(Optional.of(booking));

        assertThrows(BadRequestException.class,
                () -> classBookingService.markNoShow(10L));

        assertEquals(BookingStatus.BOOKED, booking.getStatus());
        assertEquals(0.0, booking.getPenalty());

        verify(classBookingRepository, never())
                .save(any(ClassBooking.class));
    }

    // Verifies that different penalty implementations return different amounts.
    @Test
    void testSwitchablePenaltyRules() {

        PenaltyRule standardRule = new StandardPenaltyRule();
        PenaltyRule noShowRule = new NoShowPenaltyRule(500.0);

        assertEquals(0.0, standardRule.calculatePenalty());
        assertEquals(500.0, noShowRule.calculatePenalty());
    }
}