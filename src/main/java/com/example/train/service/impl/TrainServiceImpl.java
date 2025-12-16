package com.example.train.service.impl;

import com.example.train.model.RouteStop;
import com.example.train.model.StationScheduleItem;
import com.example.train.model.TrainSchedule;
import com.example.train.model.TrainStatus;
import com.example.train.repository.jdbc.RouteStopDao;
import com.example.train.repository.jdbc.StationScheduleJdbcClientDao;
import com.example.train.repository.jdbc.TrainScheduleDao;
import com.example.train.service.TrainService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class TrainServiceImpl implements TrainService {

    private final TrainScheduleDao trainDao;
    private final RouteStopDao routeDao;
    private final StationScheduleJdbcClientDao stationDao;

    public TrainServiceImpl(
            TrainScheduleDao trainDao,
            RouteStopDao routeDao,
            StationScheduleJdbcClientDao stationDao
    ) {
        this.trainDao = trainDao;
        this.routeDao = routeDao;
        this.stationDao = stationDao;
    }

    @Override
    public Long createTrain(TrainSchedule train) {
        return trainDao.create(train);
    }

    @Override
    public Optional<TrainSchedule> getTrain(Long id) {
        return trainDao.findById(id);
    }

    @Override
    public void updateTrain(TrainSchedule train) {
        trainDao.update(train);
    }

    @Override
    public void deleteTrain(Long id) {
        routeDao.deleteByTrainId(id);
        trainDao.delete(id);
    }

    @Override
    public List<TrainSchedule> getTrainsPage(int page, int size) {
        validatePaging(page, size);
        return trainDao.findPage(page, size);
    }

    @Override
    public List<TrainSchedule> getTrainsByStatusPaged(
            TrainStatus status,
            int page,
            int size
    ) {
        validatePaging(page, size);
        return trainDao.findByStatusPage(status, page, size);
    }

    @Override
    @Transactional
    public Long createTrainWithRoute(TrainSchedule train, List<RouteStop> stops) {
        Long trainId = trainDao.create(train);
        for (RouteStop stop : stops) {
            routeDao.create(trainId, stop);
        }
        return trainId;
    }

    @Override
    public List<RouteStop> getRoute(Long trainId) {
        return routeDao.findByTrainId(trainId);
    }

    @Override
    public List<StationScheduleItem> getStationSchedule(String station) {
        return stationDao.findByStation(station);
    }

    private void validatePaging(int page, int size) {
        if (page < 0 || size <= 0 || size > 100) {
            throw new IllegalArgumentException("Invalid pagination parameters");
        }
    }
}
