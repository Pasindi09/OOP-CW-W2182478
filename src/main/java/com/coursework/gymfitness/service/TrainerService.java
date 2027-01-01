package com.coursework.gymfitness.service;

import com.coursework.gymfitness.model.Trainer;
import com.coursework.gymfitness.model.FitnessClass;
import com.coursework.gymfitness.repository.TrainerRepository;
import com.coursework.gymfitness.repository.FitnessClassRepository;
import com.coursework.gymfitness.exception.ResourceNotFoundException;
import com.coursework.gymfitness.exception.BadRequestException;
import com.coursework.gymfitness.exception.ConflictException;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TrainerService {

    private final TrainerRepository trainerRepository;
    private final FitnessClassRepository fitnessClassRepository;

    public TrainerService(TrainerRepository trainerRepository,
                          FitnessClassRepository fitnessClassRepository) {
        this.trainerRepository = trainerRepository;
        this.fitnessClassRepository = fitnessClassRepository;
    }

    public List<Trainer> getAllTrainers() {
        return trainerRepository.findAll();
    }

    public Trainer getTrainerById(Long id) {
        return trainerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Trainer not found with ID: " + id));
    }

    public Trainer createTrainer(Trainer trainer) {

        validateTrainer(trainer);

        if (trainer.getId() == null || trainer.getId() <= 0) {
            throw new BadRequestException("Invalid trainer ID");
        }

        if (trainerRepository.findById(trainer.getId()).isPresent()) {
            throw new ConflictException("Trainer ID already exists");
        }

        return trainerRepository.save(trainer);
    }

    private void validateTrainer(Trainer trainer) {

        if (trainer == null) {
            throw new BadRequestException("Trainer is required");
        }

        if (trainer.getName() == null || trainer.getName().isBlank()) {
            throw new BadRequestException("Trainer name is required");
        }

        if (trainer.getEmail() == null || trainer.getEmail().isBlank()
                || !trainer.getEmail().contains("@")) {
            throw new BadRequestException("Invalid email address");
        }

        if (trainer.getSpecialization() == null
                || trainer.getSpecialization().isBlank()) {
            throw new BadRequestException("Specialization is required");
        }
    }

    public Trainer updateTrainer(Long id, Trainer trainer) {

        Trainer existingTrainer = getTrainerById(id);

        validateTrainer(trainer);

        existingTrainer.setName(trainer.getName());
        existingTrainer.setEmail(trainer.getEmail());
        existingTrainer.setSpecialization(trainer.getSpecialization());

        return trainerRepository.save(existingTrainer);
    }

    public void deleteTrainer(Long id) {

        getTrainerById(id);

        for (FitnessClass fitnessClass : fitnessClassRepository.findAll()) {

            if (fitnessClass.getTrainer().getId().equals(id)) {
                throw new ConflictException(
                        "Cannot delete trainer assigned to existing fitness classes");
            }
        }

        trainerRepository.deleteById(id);
    }
}