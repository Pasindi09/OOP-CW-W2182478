package com.coursework.gymfitness.controller;

import com.coursework.gymfitness.model.FitnessClass;
import com.coursework.gymfitness.service.FitnessClassService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/classes")
@Tag(name = "Fitness Class Controller")
public class FitnessClassController {

    private final FitnessClassService fitnessClassService;

    public FitnessClassController(FitnessClassService fitnessClassService) {
        this.fitnessClassService = fitnessClassService;
    }

    @Operation(summary = "Retrieve or search fitness classes")
    @GetMapping
    public List<FitnessClass> getAllFitnessClasses(
            @RequestParam(name = "name", required = false) String name) {

        if (name == null || name.isBlank()) {
            return fitnessClassService.getAllFitnessClasses();
        }

        return fitnessClassService.searchFitnessClasses(name);
    }

    @Operation(summary = "Retrieve a fitness class by ID")
    @GetMapping("/{id}")
    public FitnessClass getFitnessClassById(@PathVariable("id") Long id) {
        return fitnessClassService.getFitnessClassById(id);
    }

    @Operation(summary = "Create a new fitness class")
    @PostMapping
    public ResponseEntity<FitnessClass> createFitnessClass(
            @RequestBody FitnessClass fitnessClass) {

        FitnessClass createdClass =
                fitnessClassService.createFitnessClass(fitnessClass);

        return new ResponseEntity<>(createdClass, HttpStatus.CREATED);
    }

    @Operation(summary = "Update an existing fitness class")
    @PutMapping("/{id}")
    public FitnessClass updateFitnessClass(
            @PathVariable("id") Long id,
            @RequestBody FitnessClass fitnessClass) {

        return fitnessClassService.updateFitnessClass(id, fitnessClass);
    }

    @Operation(summary = "Delete a fitness class")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFitnessClass(
            @PathVariable("id") Long id) {

        fitnessClassService.deleteFitnessClass(id);

        return ResponseEntity.noContent().build();
    }
}