package com.example.train.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "train_schedule")
@Getter
@Setter
public class TrainSchedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // AUTOINCREMENT
    private Long id;

    @Column(name = "train_number", nullable = false, unique = true)
    private String trainNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TrainStatus status;

    @OneToMany(
            mappedBy = "train",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.EAGER
    )
    @OrderBy("stopOrder ASC")
    @JsonManagedReference
    private List<RouteStop> routeStops = new ArrayList<>();

    @Transient
    public LocalTime getDepartureTime() {
        return routeStops.isEmpty()
                ? null
                : routeStops.get(0).getDepartureTime();
    }

    @Transient
    public LocalTime getArrivalTime() {
        return routeStops.isEmpty()
                ? null
                : routeStops.get(routeStops.size() - 1).getArrivalTime();
    }
}
