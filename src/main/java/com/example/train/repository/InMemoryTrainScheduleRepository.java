package com.example.train.repository;

import com.example.train.model.RouteStop;
import com.example.train.model.TrainSchedule;
import com.example.train.model.TrainStatus;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.time.LocalTime;
import java.util.*;

@Repository
public class InMemoryTrainScheduleRepository
        implements TrainScheduleRepository {

    private final Map<Long, TrainSchedule> storage = new HashMap<>();
    private long idSeq = 1;

    @PostConstruct
    void init() {

        TrainSchedule t1 = new TrainSchedule();
        t1.setId(idSeq++);
        t1.setTrainNumber("IC-743");
        t1.setStatus(TrainStatus.ON_TIME);

        t1.getRouteStops().add(stop("Kyiv", 1, null, LocalTime.of(8, 0)));
        t1.getRouteStops().add(stop("Vinnytsia", 2, LocalTime.of(10, 0), LocalTime.of(10, 10)));
        t1.getRouteStops().add(stop("Lviv", 3, LocalTime.of(13, 30), null));

        storage.put(t1.getId(), t1);


        TrainSchedule t2 = new TrainSchedule();
        t2.setId(idSeq++);
        t2.setTrainNumber("RE-215");
        t2.setStatus(TrainStatus.DELAYED);

        t2.getRouteStops().add(stop("Kyiv", 1, null, LocalTime.of(9, 15)));
        t2.getRouteStops().add(stop("Fastiv", 2, LocalTime.of(10, 0), LocalTime.of(10, 5)));
        t2.getRouteStops().add(stop("Bila Tserkva", 3, LocalTime.of(10, 45), null));

        storage.put(t2.getId(), t2);


        TrainSchedule t3 = new TrainSchedule();
        t3.setId(idSeq++);
        t3.setTrainNumber("N-101");
        t3.setStatus(TrainStatus.CANCELLED);

        t3.getRouteStops().add(stop("Kharkiv", 1, null, LocalTime.of(22, 0)));
        t3.getRouteStops().add(stop("Poltava", 2, LocalTime.of(0, 30), LocalTime.of(0, 45)));
        t3.getRouteStops().add(stop("Kyiv", 3, LocalTime.of(3, 30), null));

        storage.put(t3.getId(), t3);
    }

    private RouteStop stop(String name, int order,
                           LocalTime arrival,
                           LocalTime departure) {
        RouteStop s = new RouteStop();
        s.setStationName(name);
        s.setStopOrder(order);
        s.setArrivalTime(arrival);
        s.setDepartureTime(departure);
        return s;
    }

    @Override
    public List<TrainSchedule> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public Optional<TrainSchedule> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public void save(TrainSchedule train) {
        if (train.getId() == null) {
            train.setId(idSeq++);
        }
        storage.put(train.getId(), train);
    }

    @Override
    public void deleteById(Long id) {
        storage.remove(id);
    }

    @Override
    public boolean existsById(Long id) {
        return storage.containsKey(id);
    }
}

