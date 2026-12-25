package com.coursework.gymfitness.repository;
import com.coursework.gymfitness.model.ClassBooking;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class InMemoryClassBookingRepository implements ClassBookingRepository {

    private final Map<Long, ClassBooking> classBookings = new HashMap<>();

    @Override
    public ClassBooking save(ClassBooking entity) {
        classBookings.put(entity.getId(),entity);
        return entity;
    }

    @Override
    public Optional<ClassBooking> findById(Long id) {
        return Optional.ofNullable(classBookings.get(id));
    }

    @Override
    public List<ClassBooking> findAll() {
        return new ArrayList<>(classBookings.values());
    }

    @Override
    public void deleteById(Long id) {
        classBookings.remove(id);
    }
}
