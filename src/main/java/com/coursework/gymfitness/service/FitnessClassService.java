package com.coursework.gymfitness.service;

import com.coursework.gymfitness.model.FitnessClass;
import com.coursework.gymfitness.model.Trainer;
import com.coursework.gymfitness.model.ClassBooking;
import com.coursework.gymfitness.model.BookingStatus;
import com.coursework.gymfitness.repository.FitnessClassRepository;
import com.coursework.gymfitness.repository.TrainerRepository;
import com.coursework.gymfitness.repository.ClassBookingRepository;
import com.coursework.gymfitness.exception.ResourceNotFoundException;
import com.coursework.gymfitness.exception.BadRequestException;
import com.coursework.gymfitness.exception.ConflictException;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FitnessClassService {

    private final FitnessClassRepository fitnessClassRepository;
    private final TrainerRepository trainerRepository;
    private final ClassBookingRepository classBookingRepository;

    public FitnessClassService(
            FitnessClassRepository fitnessClassRepository,
            TrainerRepository trainerRepository,
            ClassBookingRepository classBookingRepository) {

        this.fitnessClassRepository = fitnessClassRepository;
        this.trainerRepository = trainerRepository;
        this.classBookingRepository = classBookingRepository;
    }

    public List<FitnessClass> getAllFitnessClasses() {
        return fitnessClassRepository.findAll();
    }

    public FitnessClass getFitnessClassById(Long id) {
        return fitnessClassRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Fitness class not found with ID: " + id));
    }

    private void validateFitnessClass(FitnessClass fitnessClass) {

        if (fitnessClass == null) {
            throw new BadRequestException("Fitness class is required");
        }

        if (fitnessClass.getName() == null
                || fitnessClass.getName().isBlank()) {
            throw new BadRequestException("Fitness class name is required");
        }

        if (fitnessClass.getCapacity() <= 0) {
            throw new BadRequestException("Capacity must be greater than zero");
        }

        if (fitnessClass.getStartTime() == null) {
            throw new BadRequestException("Start time is required");
        }

        if (fitnessClass.getTrainer() == null
                || fitnessClass.getTrainer().getId() == null) {
            throw new BadRequestException("Trainer is required");
        }
    }

    private Trainer getAssignedTrainer(FitnessClass fitnessClass) {

        Long trainerId = fitnessClass.getTrainer().getId();

        return trainerRepository.findById(trainerId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Trainer not found with ID: " + trainerId));
    }

    public FitnessClass createFitnessClass(FitnessClass fitnessClass) {

        validateFitnessClass(fitnessClass);

        if (fitnessClass.getId() == null || fitnessClass.getId() <= 0) {
            throw new BadRequestException("Invalid fitness class ID");
        }

        if (fitnessClassRepository.findById(fitnessClass.getId()).isPresent()) {
            throw new ConflictException("Fitness class ID already exists");
        }

        Trainer trainer = getAssignedTrainer(fitnessClass);
        fitnessClass.setTrainer(trainer);

        return fitnessClassRepository.save(fitnessClass);
    }

    public FitnessClass updateFitnessClass(Long id, FitnessClass fitnessClass) {

        FitnessClass existingClass = getFitnessClassById(id);

        validateFitnessClass(fitnessClass);

        Trainer trainer = getAssignedTrainer(fitnessClass);

        int activeBookings = 0;

        for (ClassBooking booking : classBookingRepository.findAll()) {

            if (booking.getFitnessClass().getId().equals(id)
                    && booking.getStatus() == BookingStatus.BOOKED) {

                activeBookings++;
            }
        }

        if (fitnessClass.getCapacity() < activeBookings) {
            throw new ConflictException(
                    "Capacity cannot be less than existing active bookings");
        }

        existingClass.setName(fitnessClass.getName());
        existingClass.setCapacity(fitnessClass.getCapacity());
        existingClass.setStartTime(fitnessClass.getStartTime());
        existingClass.setTrainer(trainer);

        return fitnessClassRepository.save(existingClass);
    }

    public void deleteFitnessClass(Long id) {

        getFitnessClassById(id);

        for (ClassBooking booking : classBookingRepository.findAll()) {

            if (booking.getFitnessClass().getId().equals(id)) {

                throw new ConflictException(
                        "Cannot delete fitness class with existing bookings");
            }
        }

        fitnessClassRepository.deleteById(id);
    }

    public List<FitnessClass> searchFitnessClasses(String name) {

        return fitnessClassRepository.findAll()
                .stream()
                .filter(fitnessClass -> fitnessClass.getName()
                        .toLowerCase().contains(name.toLowerCase()))
                .toList();
    }
}