package com.example.train.repository;

import com.example.train.model.TrainSchedule;

import java.util.List;
import java.util.Optional;

public interface TrainScheduleRepository {
    List<TrainSchedule> findAll();
    Optional<TrainSchedule> findById(Long id);
    void save(TrainSchedule train);
    void deleteById(Long id);
    boolean existsById(Long id);
}