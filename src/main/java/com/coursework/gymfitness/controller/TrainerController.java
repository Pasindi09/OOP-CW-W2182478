package com.coursework.gymfitness.controller;

import com.coursework.gymfitness.model.Trainer;
import com.coursework.gymfitness.service.TrainerService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/trainers")
@Tag(name = "Trainer Controller")
public class TrainerController {

    private final TrainerService trainerService;

    public TrainerController(TrainerService trainerService) {
        this.trainerService = trainerService;
    }

    @Operation(summary = "Retrieve all trainers")
    @GetMapping
    public List<Trainer> getAllTrainers() {
        return trainerService.getAllTrainers();
    }

    @Operation(summary = "Retrieve a trainer by ID")
    @GetMapping("/{id}")
    public Trainer getTrainerById(@PathVariable("id") Long id) {
        return trainerService.getTrainerById(id);
    }

    // Returns HTTP 201 after successfully creating a trainer.
    @Operation(summary = "Create a new trainer")
    @PostMapping
    public ResponseEntity<Trainer> createTrainer(
            @RequestBody Trainer trainer) {

        Trainer createdTrainer = trainerService.createTrainer(trainer);

        return new ResponseEntity<>(createdTrainer, HttpStatus.CREATED);
    }

    @Operation(summary = "Update an existing trainer")
    @PutMapping("/{id}")
    public Trainer updateTrainer(
            @PathVariable("id") Long id,
            @RequestBody Trainer trainer) {

        return trainerService.updateTrainer(id, trainer);
    }

    // Returns HTTP 204 after successful deletion.
    @Operation(summary = "Delete a trainer")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTrainer(
            @PathVariable("id") Long id) {

        trainerService.deleteTrainer(id);

        return ResponseEntity.noContent().build();
    }
}