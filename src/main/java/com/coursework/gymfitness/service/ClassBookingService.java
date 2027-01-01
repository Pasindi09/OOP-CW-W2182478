package com.coursework.gymfitness.service;

import com.coursework.gymfitness.model.*;
import com.coursework.gymfitness.repository.ClassBookingRepository;
import com.coursework.gymfitness.repository.MemberRepository;
import com.coursework.gymfitness.repository.FitnessClassRepository;
import com.coursework.gymfitness.exception.BadRequestException;
import com.coursework.gymfitness.exception.ConflictException;
import com.coursework.gymfitness.exception.ResourceNotFoundException;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClassBookingService {

    private final ClassBookingRepository classBookingRepository;
    private final MemberRepository memberRepository;
    private final FitnessClassRepository fitnessClassRepository;

    public ClassBookingService(
            ClassBookingRepository classBookingRepository,
            MemberRepository memberRepository,
            FitnessClassRepository fitnessClassRepository) {

        this.classBookingRepository = classBookingRepository;
        this.memberRepository = memberRepository;
        this.fitnessClassRepository = fitnessClassRepository;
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

        return classBookingRepository.save(booking);
    }
}