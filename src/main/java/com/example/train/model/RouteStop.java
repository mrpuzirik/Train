package com.example.train.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalTime;

@Entity
@Table(name = "route_stop")
@Getter
@Setter
@NamedQuery(
        name = "RouteStop.findByStation",
        query = """
            SELECT r
            FROM RouteStop r
            WHERE r.stationName = :station
            ORDER BY r.arrivalTime
        """
)
public class RouteStop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JsonBackReference
    @JoinColumn(name = "train_id", nullable = false)
    private TrainSchedule train;

    @Column(name = "station_name", nullable = false)
    private String stationName;

    @Column(name = "arrival_time")
    private LocalTime arrivalTime;

    @Column(name = "departure_time")
    private LocalTime departureTime;

    @Column(name = "stop_order", nullable = false)
    private Integer stopOrder;
}
