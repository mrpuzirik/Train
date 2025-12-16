package com.example.train.repository.jdbc;

import com.example.train.model.TrainSchedule;
import com.example.train.model.TrainStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.util.List;
import java.util.Optional;

@Repository
public class TrainScheduleJdbcTemplateDao implements TrainScheduleDao {

    private final JdbcTemplate jdbc;

    public TrainScheduleJdbcTemplateDao(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private final RowMapper<TrainSchedule> mapper = (rs, rowNum) -> {
        TrainSchedule t = new TrainSchedule();
        t.setId(rs.getLong("id"));
        t.setTrainNumber(rs.getString("train_number"));
        t.setStatus(TrainStatus.valueOf(rs.getString("status")));
        return t;
    };

    @Override
    public Long create(TrainSchedule train) {
        String sql = """
            INSERT INTO train_schedule (train_number, status)
            VALUES (?, ?)
        """;

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbc.update(con -> {
            PreparedStatement ps = con.prepareStatement(
                    sql,
                    PreparedStatement.RETURN_GENERATED_KEYS
            );
            ps.setString(1, train.getTrainNumber());
            ps.setString(2, train.getStatus().name());
            return ps;
        }, keyHolder);

        return keyHolder.getKey().longValue();
    }

    @Override
    public Optional<TrainSchedule> findById(Long id) {
        String sql = """
            SELECT id, train_number, status
            FROM train_schedule
            WHERE id = ?
        """;

        List<TrainSchedule> list = jdbc.query(sql, mapper, id);
        return list.stream().findFirst();
    }

    @Override
    public void update(TrainSchedule train) {
        jdbc.update("""
            UPDATE train_schedule
            SET train_number = ?, status = ?
            WHERE id = ?
        """,
                train.getTrainNumber(),
                train.getStatus().name(),
                train.getId()
        );
    }

    @Override
    public void delete(Long id) {
        jdbc.update("DELETE FROM train_schedule WHERE id = ?", id);
    }

    @Override
    public List<TrainSchedule> findPage(int page, int size) {
        int offset = page * size;

        return jdbc.query("""
            SELECT id, train_number, status
            FROM train_schedule
            ORDER BY id
            LIMIT ? OFFSET ?
        """, mapper, size, offset);
    }

    @Override
    public List<TrainSchedule> findByStatusPage(
            TrainStatus status,
            int page,
            int size
    ) {
        int offset = page * size;

        return jdbc.query("""
            SELECT id, train_number, status
            FROM train_schedule
            WHERE status = ?
            ORDER BY id
            LIMIT ? OFFSET ?
        """, mapper, status.name(), size, offset);
    }

    @Override
    public long count() {
        return jdbc.queryForObject(
                "SELECT COUNT(*) FROM train_schedule",
                Long.class
        );
    }

    @Override
    public long countByStatus(TrainStatus status) {
        return jdbc.queryForObject("""
            SELECT COUNT(*)
            FROM train_schedule
            WHERE status = ?
        """, Long.class, status.name());
    }
}
