package com.coursework.gymfitness.repository;

import java.util.Optional;
import java.util.List;

public interface CrudStore<T,ID> {

    T save(T entity);
    Optional<T> findById(ID id);
    List<T> findAll();
    void deleteById(ID id);


}
