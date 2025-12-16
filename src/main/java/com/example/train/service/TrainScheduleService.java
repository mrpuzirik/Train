package com.example.train.service;

import com.example.train.model.StationScheduleItem;
import com.example.train.model.TrainSchedule;
import com.example.train.model.RouteStop;
import com.example.train.repository.TrainScheduleRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class TrainScheduleService {

    private final TrainScheduleRepository repository;

    public TrainScheduleService(TrainScheduleRepository repository) {
        this.repository = repository;
    }

    public List<TrainSchedule> getAll() {
        return repository.findAll();
    }

    public TrainSchedule getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Train not found with id: " + id)
                );
    }

    public void save(TrainSchedule train) {
        repository.save(train);
    }

    public void update(Long id, TrainSchedule updated) {
        TrainSchedule existing = getById(id);
        existing.setTrainNumber(updated.getTrainNumber());
        existing.setStatus(updated.getStatus());
        existing.setRouteStops(updated.getRouteStops());
        repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public List<TrainSchedule> searchByRoute(String from, String to) {
        return repository.findAll().stream()
                .filter(train -> {
                    int fromOrder = -1;
                    int toOrder = -1;

                    for (var stop : train.getRouteStops()) {
                        if (stop.getStationName().equalsIgnoreCase(from)) {
                            fromOrder = stop.getStopOrder();
                        }
                        if (stop.getStationName().equalsIgnoreCase(to)) {
                            toOrder = stop.getStopOrder();
                        }
                    }
                    return fromOrder != -1 && toOrder != -1 && fromOrder < toOrder;
                })
                .toList();
    }

    public void addStop(Long trainId, RouteStop stop) {
        if (stop.getStopOrder() <= 0) {
            throw new IllegalArgumentException(
                    "Stop order must be greater than 0"
            );
        }

        TrainSchedule train = getById(trainId);
        int newOrder = stop.getStopOrder();

        for (RouteStop existing : train.getRouteStops()) {
            if (existing.getStopOrder() >= newOrder) {
                existing.setStopOrder(existing.getStopOrder() + 1);
            }
        }

        train.getRouteStops().add(stop);

        train.getRouteStops().sort(
                Comparator.comparingInt(RouteStop::getStopOrder)
        );

        repository.save(train);
    }

    public void updateRoute(Long trainId, List<RouteStop> stops) {
        TrainSchedule train = getById(trainId);
        train.setRouteStops(stops);
        repository.save(train);
    }

    public void clearRoute(Long trainId) {
        TrainSchedule train = getById(trainId);
        train.getRouteStops().clear();
        repository.save(train);
    }

    public List<StationScheduleItem> getScheduleForStation(String station) {
        return repository.findAll().stream()
                .flatMap(train ->
                        train.getRouteStops().stream()
                                .filter(stop ->
                                        stop.getStationName().equalsIgnoreCase(station))
                                .map(stop ->
                                        new StationScheduleItem(
                                                train.getTrainNumber(),
                                                train.getStatus(),
                                                stop.getArrivalTime(),
                                                stop.getDepartureTime()
                                        )
                                )
                )
                .toList();
    }
}
