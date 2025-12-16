package com.example.train.repository.jpa;

import com.example.train.model.TrainSchedule;
import com.example.train.model.TrainStatus;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface TrainScheduleRepository
        extends CrudRepository<TrainSchedule, Long> {


    List<TrainSchedule> findByStatus(TrainStatus status);

    boolean existsByTrainNumber(String trainNumber);
}