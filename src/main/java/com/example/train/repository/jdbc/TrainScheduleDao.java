package com.example.train.repository.jdbc;

import com.example.train.model.TrainSchedule;
import com.example.train.model.TrainStatus;

import java.util.List;
import java.util.Optional;

public interface TrainScheduleDao {

    Long create(TrainSchedule train);

    Optional<TrainSchedule> findById(Long id);

    void update(TrainSchedule train);

    void delete(Long id);

    List<TrainSchedule> findPage(int page, int size);

    List<TrainSchedule> findByStatusPage(
            TrainStatus status,
            int page,
            int size
    );

    long count();

    long countByStatus(TrainStatus status);
}