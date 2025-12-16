package com.example.train.service.impl;

import com.example.train.model.RouteStop;
import com.example.train.model.StationScheduleItem;
import com.example.train.model.TrainSchedule;
import com.example.train.model.TrainStatus;
import com.example.train.repository.jpa.RouteStopRepository;
import com.example.train.repository.jpa.TrainScheduleRepository;
import com.example.train.service.TrainService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TrainServiceImpl implements TrainService {

    private final TrainScheduleRepository trainRepository;
    private final RouteStopRepository routeStopRepository;
    private final TrainScheduleRepository trainScheduleRepository;

    public TrainServiceImpl(
            TrainScheduleRepository trainRepository,
            RouteStopRepository routeStopRepository,
            TrainScheduleRepository trainScheduleRepository) {
        this.trainRepository = trainRepository;
        this.routeStopRepository = routeStopRepository;
        this.trainScheduleRepository = trainScheduleRepository;
    }

    @Override
    public Long createTrain(TrainSchedule train) {
        return trainRepository.save(train).getId();
    }

    @Override
    public Optional<TrainSchedule> getTrain(Long id) {
        return trainRepository.findById(id);
    }

    @Override
    public void updateTrain(TrainSchedule train) {
        trainRepository.save(train);
    }

    @Override
    public void deleteTrain(Long id) {
        trainRepository.deleteById(id);
    }

    @Override
    public List<TrainSchedule> getTrainsByStatus(TrainStatus status) {
        return trainRepository.findByStatus(status);
    }

    @Override
    @Transactional
    public Long createTrainWithRoute(
            TrainSchedule train,
            List<RouteStop> stops
    ) {
        for (RouteStop stop : stops) {
            stop.setTrain(train);
            train.getRouteStops().add(stop);
        }
        return trainRepository.save(train).getId();
    }

    @Override
    public List<RouteStop> getRoute(Long trainId) {
        return routeStopRepository.findByTrainId(trainId);
    }

    @Override
    public List<TrainSchedule> getAllTrains() {
        return (List<TrainSchedule>) trainScheduleRepository.findAll();
    }

    @Override
    @Transactional
    public List<StationScheduleItem> getStationSchedule(String station) {
        if (station == null || station.isBlank()) {
            throw new IllegalArgumentException("Station name is required");
        }

        return routeStopRepository.findByStationName(station)
                .stream()
                .map(stop -> new StationScheduleItem(
                        stop.getTrain().getTrainNumber(),
                        stop.getTrain().getStatus(),
                        stop.getArrivalTime(),
                        stop.getDepartureTime()
                ))
                .toList();
    }
}
