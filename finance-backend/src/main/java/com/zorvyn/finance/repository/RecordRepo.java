package com.zorvyn.finance.repository;

import com.zorvyn.finance.model.Record;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public class RecordRepo {

    private final JdbcTemplate jdbcTemplate;

    public RecordRepo(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Record> recordRowMapper = (rs, rowNum) -> new Record(
            rs.getLong("id"),
            rs.getBigDecimal("amount"),
            rs.getString("type"),
            rs.getString("category"),
            rs.getDate("date").toLocalDate(),
            rs.getString("notes")
    );

    public List<Record> findAll() {
        return jdbcTemplate.query("SELECT * FROM records ORDER BY date DESC", recordRowMapper);
    }
    
    public Optional<Record> findById(Long id) {
        return jdbcTemplate.query("SELECT * FROM records WHERE id = ?", recordRowMapper, id).stream().findFirst();
    }

    public void save(Record record) {
        String sql = "INSERT INTO records (amount, type, category, date, notes) VALUES (?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql, record.getAmount(), record.getType(), record.getCategory(), record.getDate(), record.getNotes());
    }

    public void update(Record record) {
        String sql = "UPDATE records SET amount = ?, type = ?, category = ?, date = ?, notes = ? WHERE id = ?";
        jdbcTemplate.update(sql, record.getAmount(), record.getType(), record.getCategory(), record.getDate(), record.getNotes(), record.getId());
    }

    public void delete(Long id) {
        jdbcTemplate.update("DELETE FROM records WHERE id = ?", id);
    }

    
    public BigDecimal getTotalAmountByType(String type) {
        String sql = "SELECT COALESCE(SUM(amount), 0) FROM records WHERE type = ?";
        return jdbcTemplate.queryForObject(sql, BigDecimal.class, type);
    }
}
