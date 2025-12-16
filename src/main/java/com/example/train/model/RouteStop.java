package com.example.train.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.time.LocalTime;

@Getter
@Setter
@Component
@Scope("prototype")
public class RouteStop {
    private Long id;
    private String stationName;
    private LocalTime arrivalTime;
    private LocalTime departureTime;
    private int stopOrder;

}
