package com.example.train.model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class TrainSchedule {
    private Long id;
    private String trainNumber;
    private TrainStatus status;
    private List<RouteStop> routeStops = new ArrayList<>();

    public LocalTime getDepartureTime() {
        return routeStops.isEmpty()
                ? null
                : routeStops.get(0).getDepartureTime();
    }

    public LocalTime getArrivalTime() {
        return routeStops.isEmpty()
                ? null
                : routeStops.get(routeStops.size() - 1).getArrivalTime();
    }
}