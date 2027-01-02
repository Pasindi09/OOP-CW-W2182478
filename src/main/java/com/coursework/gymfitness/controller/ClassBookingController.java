package com.coursework.gymfitness.controller;

import com.coursework.gymfitness.model.ClassBooking;
import com.coursework.gymfitness.service.ClassBookingService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/bookings")
@Tag(name = "Class Booking Controller")
public class ClassBookingController {

    private final ClassBookingService classBookingService;

    public ClassBookingController(ClassBookingService classBookingService) {
        this.classBookingService = classBookingService;
    }

    @Operation(summary = "Retrieve all bookings")
    @GetMapping
    public List<ClassBooking> getAllBookings() {
        return classBookingService.getAllBookings();
    }

    @Operation(summary = "Retrieve a booking by ID")
    @GetMapping("/{id}")
    public ClassBooking getBookingById(@PathVariable("id") Long id) {
        return classBookingService.getBookingById(id);
    }

    // Delegates capacity, duplicate booking and penalty rules to the service.
    @Operation(summary = "Create a new class booking")
    @PostMapping
    public ResponseEntity<ClassBooking> createBooking(
            @RequestBody ClassBooking booking) {

        ClassBooking createdBooking =
                classBookingService.createBooking(booking);

        return new ResponseEntity<>(createdBooking, HttpStatus.CREATED);
    }

    // Cancels the booking without permanently deleting its history.
    @Operation(summary = "Cancel an existing booking")
    @PutMapping("/{id}/cancel")
    public ClassBooking cancelBooking(@PathVariable("id") Long id) {
        return classBookingService.cancelBooking(id);
    }

    // Applies the Variant C no-show penalty through the service layer.
    @Operation(summary = "Mark a booking as no-show and apply penalty")
    @PutMapping("/{id}/no-show")
    public ClassBooking markNoShow(@PathVariable("id") Long id) {
        return classBookingService.markNoShow(id);
    }

    @Operation(summary = "Mark a member as attended")
    @PutMapping("/{id}/attendance")
    public ClassBooking markAttendance(@PathVariable("id") Long id) {
        return classBookingService.markAttendance(id);
    }

    @Operation(summary = "Retrieve booking statistics and total penalties")
    @GetMapping("/summary")
    public Map<String, Object> getBookingSummary() {
        return classBookingService.getBookingSummary();
    }
}