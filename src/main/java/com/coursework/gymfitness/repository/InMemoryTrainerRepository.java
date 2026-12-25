package com.coursework.gymfitness.repository;

import java.util.*;

import com.coursework.gymfitness.model.Trainer;
import org.springframework.stereotype.Repository;

@Repository
public class InMemoryTrainerRepository implements TrainerRepository {

    private final Map<Long, Trainer> trainers = new HashMap<>();

    @Override
    public Trainer save(Trainer entity) {
        trainers.put(entity.getId(),entity);
        return entity;
    }

    @Override
    public Optional<Trainer> findById(Long id) {
        return Optional.ofNullable(trainers.get(id));
    }

    @Override
    public List<Trainer> findAll() {
        return new ArrayList<>(trainers.values());
    }

    @Override
    public void deleteById(Long id) {
        trainers.remove(id);
    }
}

