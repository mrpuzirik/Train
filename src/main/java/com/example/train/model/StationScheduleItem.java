package com.example.train.model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalTime;

@Getter
@Setter
public class StationScheduleItem {

    private String trainNumber;
    private TrainStatus status;
    private LocalTime arrivalTime;
    private LocalTime departureTime;

    public StationScheduleItem(String trainNumber,
                               TrainStatus status,
                               LocalTime arrivalTime,
                               LocalTime departureTime) {
        this.trainNumber = trainNumber;
        this.status = status;
        this.arrivalTime = arrivalTime;
        this.departureTime = departureTime;
    }
}
