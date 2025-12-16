package com.example.train.repository.jdbc;

import com.example.train.model.StationScheduleItem;
import com.example.train.model.TrainStatus;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.time.LocalTime;
import java.util.List;

@Repository
public class StationScheduleJdbcClientDao {

    private final JdbcClient jdbc;

    public StationScheduleJdbcClientDao(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    public List<StationScheduleItem> findByStation(String station) {
        return jdbc.sql("""
            SELECT t.train_number,
                   t.status,
                   r.arrival_time,
                   r.departure_time
            FROM train_schedule t
            JOIN route_stop r ON t.id = r.train_id
            WHERE r.station_name = :station
            ORDER BY r.arrival_time
        """)
                .param("station", station)
                .query((rs, rowNum) ->
                        new StationScheduleItem(
                                rs.getString("train_number"),
                                TrainStatus.valueOf(rs.getString("status")),
                                parse(rs.getString("arrival_time")),
                                parse(rs.getString("departure_time"))
                        )
                )
                .list();
    }

    private LocalTime parse(String value) {
        return value == null ? null : LocalTime.parse(value);
    }
}
