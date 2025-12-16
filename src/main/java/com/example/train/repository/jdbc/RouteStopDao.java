package com.example.train.repository.jdbc;

import com.example.train.model.RouteStop;

import java.util.List;
import java.util.Optional;

public interface RouteStopDao {

    void create(Long trainId, RouteStop stop);

    List<RouteStop> findByTrainId(Long trainId);

    void deleteByTrainId(Long trainId);

    Optional<RouteStop> findById(Long id);

    void update(RouteStop stop);

    void delete(Long id);
}
