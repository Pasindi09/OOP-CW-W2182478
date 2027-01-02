package com.coursework.gymfitness.service;

import com.coursework.gymfitness.model.*;
import com.coursework.gymfitness.repository.ClassBookingRepository;
import com.coursework.gymfitness.repository.MemberRepository;
import com.coursework.gymfitness.repository.FitnessClassRepository;
import com.coursework.gymfitness.exception.BadRequestException;
import com.coursework.gymfitness.exception.ConflictException;
import com.coursework.gymfitness.exception.ResourceNotFoundException;
import com.coursework.gymfitness.rule.PenaltyRule;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.LinkedHashMap;

@Service
public class ClassBookingService {

    private final PenaltyRule penaltyRule;
    private final ClassBookingRepository classBookingRepository;
    private final MemberRepository memberRepository;
    private final FitnessClassRepository fitnessClassRepository;

    public ClassBookingService(
            ClassBookingRepository classBookingRepository,
            MemberRepository memberRepository,
            FitnessClassRepository fitnessClassRepository,
            PenaltyRule penaltyRule) {

        this.classBookingRepository = classBookingRepository;
        this.memberRepository = memberRepository;
        this.fitnessClassRepository = fitnessClassRepository;
        this.penaltyRule = penaltyRule;
    }

    public List<ClassBooking> getAllBookings() {
        return classBookingRepository.findAll();
    }

    public ClassBooking getBookingById(Long id) {
        return classBookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Booking not found with ID: " + id));
    }

    private void validateBookingAvailability(
            Member member, FitnessClass fitnessClass) {

        // Prevents bookings for classes that have already started.
        if (!fitnessClass.getStartTime().isAfter(LocalDateTime.now())) {
            throw new BadRequestException(
                    "Cannot book a class that has already started");
        }

        int activeBookings = 0;

        for (ClassBooking existingBooking : classBookingRepository.findAll()) {

            if (existingBooking.getFitnessClass().getId()
                    .equals(fitnessClass.getId())
                    && existingBooking.getStatus() == BookingStatus.BOOKED) {

                // Prevents duplicate bookings for the same member and class.
                if (existingBooking.getMember().getId().equals(member.getId())) {
                    throw new ConflictException(
                            "Member has already booked this class");
                }

                activeBookings++;
            }
        }

        // Prevents bookings when the class has reached its maximum capacity.
        if (activeBookings >= fitnessClass.getCapacity()) {
            throw new ConflictException("Fitness class is full");
        }
    }

    public ClassBooking createBooking(ClassBooking booking) {

        if (booking == null) {
            throw new BadRequestException("Booking is required");
        }

        if (booking.getId() == null || booking.getId() <= 0) {
            throw new BadRequestException("Invalid booking ID");
        }

        if (classBookingRepository.findById(booking.getId()).isPresent()) {
            throw new ConflictException("Booking ID already exists");
        }

        if (booking.getMember() == null
                || booking.getMember().getId() == null) {
            throw new BadRequestException("Member is required");
        }

        if (booking.getFitnessClass() == null
                || booking.getFitnessClass().getId() == null) {
            throw new BadRequestException("Fitness class is required");
        }

        Member member = memberRepository
                .findById(booking.getMember().getId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Member not found"));

        FitnessClass fitnessClass = fitnessClassRepository
                .findById(booking.getFitnessClass().getId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Fitness class not found"));

        validateBookingAvailability(member, fitnessClass);

        // Initializes booking details instead of trusting client-supplied values.
        booking.setMember(member);
        booking.setFitnessClass(fitnessClass);
        booking.setBookingTime(LocalDateTime.now());
        booking.setStatus(BookingStatus.BOOKED);
        booking.setPenalty(0.0);

        // Calculates the potential no-show penalty using the selected rule.
        booking.setPotentialNoShowPenalty(penaltyRule.calculatePenalty());

        return classBookingRepository.save(booking);
    }

    public List<ClassBooking> getMemberBookingHistory(Long memberId) {

        memberRepository.findById(memberId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Member not found with ID: " + memberId));

        List<ClassBooking> bookings = new ArrayList<>();

        // Collects all bookings belonging to the specified member.
        for (ClassBooking booking : classBookingRepository.findAll()) {

            if (booking.getMember().getId().equals(memberId)) {
                bookings.add(booking);
            }
        }

        return bookings;
    }

    public ClassBooking cancelBooking(Long id) {

        ClassBooking booking = getBookingById(id);

        if (booking.getStatus() != BookingStatus.BOOKED) {
            throw new ConflictException(
                    "Only active bookings can be cancelled");
        }

        if (!booking.getFitnessClass().getStartTime()
                .isAfter(LocalDateTime.now())) {
            throw new ConflictException(
                    "Cannot cancel a class that has already started");
        }

        // Changes the status while preserving booking history.
        booking.setStatus(BookingStatus.CANCELLED);

        return classBookingRepository.save(booking);
    }

    public ClassBooking markNoShow(Long id) {

        ClassBooking booking = getBookingById(id);

        // Only active bookings can be marked as a no-show.
        if (booking.getStatus() != BookingStatus.BOOKED) {
            throw new ConflictException(
                    "Only active bookings can be marked as no-show");
        }

        // Prevents applying a penalty before the class starts.
        if (booking.getFitnessClass().getStartTime()
                .isAfter(LocalDateTime.now())) {
            throw new BadRequestException(
                    "Cannot mark no-show before the class starts");
        }

        // Applies the penalty calculated when the booking was created.
        booking.setStatus(BookingStatus.NO_SHOW);
        booking.setPenalty(booking.getPotentialNoShowPenalty());

        return classBookingRepository.save(booking);
    }

    public ClassBooking markAttendance(Long id) {

        ClassBooking booking = getBookingById(id);

        if (booking.getStatus() != BookingStatus.BOOKED) {
            throw new ConflictException(
                    "Only active bookings can be marked as attended");
        }

        // Prevents recording attendance before the class starts.
        if (booking.getFitnessClass().getStartTime()
                .isAfter(LocalDateTime.now())) {
            throw new BadRequestException(
                    "Cannot mark attendance before the class starts");
        }

        // Members who attend the class will not receive a no-show penalty.
        booking.setStatus(BookingStatus.ATTENDED);
        booking.setPenalty(0.0);

        return classBookingRepository.save(booking);
    }

    public Map<String, Object> getBookingSummary() {

        List<ClassBooking> bookings = classBookingRepository.findAll();

        Map<String, Object> summary = new LinkedHashMap<>();

        summary.put("totalBookings", bookings.size());

        summary.put("activeBookings", bookings.stream()
                .filter(b -> b.getStatus() == BookingStatus.BOOKED)
                .count());

        summary.put("cancelledBookings", bookings.stream()
                .filter(b -> b.getStatus() == BookingStatus.CANCELLED)
                .count());

        summary.put("attendedBookings", bookings.stream()
                .filter(b -> b.getStatus() == BookingStatus.ATTENDED)
                .count());

        summary.put("noShowBookings", bookings.stream()
                .filter(b -> b.getStatus() == BookingStatus.NO_SHOW)
                .count());

        // Calculates the total penalties actually applied.
        summary.put("totalPenalties", bookings.stream()
                .mapToDouble(ClassBooking::getPenalty)
                .sum());

        return summary;
    }






}