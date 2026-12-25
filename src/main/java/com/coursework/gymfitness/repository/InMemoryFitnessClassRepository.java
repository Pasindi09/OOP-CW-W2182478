package com.coursework.gymfitness.repository;
import com.coursework.gymfitness.model.FitnessClass;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class InMemoryFitnessClassRepository implements FitnessClassRepository {

    private final Map<Long, FitnessClass> fitnessClasses = new HashMap<>();

    @Override
    public FitnessClass save(FitnessClass entity) {
        fitnessClasses.put(entity.getId(),entity);
        return entity;
    }

    @Override
    public Optional<FitnessClass> findById(Long id) {
        return Optional.ofNullable(fitnessClasses.get(id));
    }

    @Override
    public List<FitnessClass> findAll() {
        return new ArrayList<>(fitnessClasses.values());
    }

    @Override
    public void deleteById(Long id) {
        fitnessClasses.remove(id);
    }

}
