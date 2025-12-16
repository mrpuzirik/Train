package com.example.train.repository.jdbc;

import com.example.train.model.RouteStop;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Repository
public class RouteStopJdbcClientDao implements RouteStopDao {

    private final JdbcClient jdbc;

    public RouteStopJdbcClientDao(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public void create(Long trainId, RouteStop stop) {
        jdbc.sql("""
            INSERT INTO route_stop
            (train_id, station_name, arrival_time, departure_time, stop_order)
            VALUES (:trainId, :station, :arrival, :departure, :order)
        """)
                .param("trainId", trainId)
                .param("station", stop.getStationName())
                .param("arrival", toString(stop.getArrivalTime()))
                .param("departure", toString(stop.getDepartureTime()))
                .param("order", stop.getStopOrder())
                .update();
    }

    @Override
    public List<RouteStop> findByTrainId(Long trainId) {
        return jdbc.sql("""
            SELECT station_name, arrival_time, departure_time, stop_order
            FROM route_stop
            WHERE train_id = :trainId
            ORDER BY stop_order
        """)
                .param("trainId", trainId)
                .query((rs, rowNum) -> {
                    RouteStop stop = new RouteStop();
                    stop.setStationName(rs.getString("station_name"));
                    stop.setArrivalTime(parse(rs.getString("arrival_time")));
                    stop.setDepartureTime(parse(rs.getString("departure_time")));
                    stop.setStopOrder(rs.getInt("stop_order"));
                    return stop;
                })
                .list();
    }

    @Override
    public void deleteByTrainId(Long trainId) {
        jdbc.sql("""
            DELETE FROM route_stop
            WHERE train_id = :trainId
        """)
                .param("trainId", trainId)
                .update();
    }

    @Override
    public Optional<RouteStop> findById(Long id) {
        return jdbc.sql("""
        SELECT id, station_name, arrival_time, departure_time, stop_order
        FROM route_stop
        WHERE id = :id
    """)
                .param("id", id)
                .query(RouteStop.class)
                .optional();
    }

    @Override
    public void update(RouteStop stop) {
        jdbc.sql("""
        UPDATE route_stop
        SET station_name = :station,
            arrival_time = :arrival,
            departure_time = :departure,
            stop_order = :order
        WHERE id = :id
    """)
                .param("station", stop.getStationName())
                .param("arrival", stop.getArrivalTime())
                .param("departure", stop.getDepartureTime())
                .param("order", stop.getStopOrder())
                .param("id", stop.getId())
                .update();
    }

    @Override
    public void delete(Long id) {
        jdbc.sql("DELETE FROM route_stop WHERE id = :id")
                .param("id", id)
                .update();
    }

    private String toString(LocalTime time) {
        return time == null ? null : time.toString();
    }

    private LocalTime parse(String value) {
        return value == null ? null : LocalTime.parse(value);
    }
}
