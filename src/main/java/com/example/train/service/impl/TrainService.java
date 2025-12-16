package com.example.train.service;

import com.example.train.model.RouteStop;
import com.example.train.model.StationScheduleItem;
import com.example.train.model.TrainSchedule;
import com.example.train.model.TrainStatus;

import java.util.List;
import java.util.Optional;

public interface TrainService {

    Long createTrain(TrainSchedule train);

    Optional<TrainSchedule> getTrain(Long id);

    void updateTrain(TrainSchedule train);

    void deleteTrain(Long id);

    List<TrainSchedule> getTrainsByStatus(TrainStatus status);

    Long createTrainWithRoute(TrainSchedule train, List<RouteStop> stops);

    List<TrainSchedule> getAllTrains();

    List<RouteStop> getRoute(Long trainId);

    List<StationScheduleItem> getStationSchedule(String station);
}
