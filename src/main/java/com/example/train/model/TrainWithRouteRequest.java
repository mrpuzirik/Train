package com.example.train.model;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class TrainWithRouteRequest {

    private TrainSchedule train;

    private List<RouteStop> stops;
}