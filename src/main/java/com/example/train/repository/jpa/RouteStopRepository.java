package com.example.train.repository.jpa;

import com.example.train.model.RouteStop;
import com.example.train.model.TrainSchedule;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.Collection;
import java.util.List;

public interface RouteStopRepository
        extends CrudRepository<RouteStop, Long> {

    @Query("""
        SELECT r
        FROM RouteStop r
        WHERE r.train.id = :trainId
        ORDER BY r.stopOrder
    """)
    List<RouteStop> findByTrainId(@Param("trainId") Long trainId);

    List<RouteStop> findByStationName(String stationName);
}