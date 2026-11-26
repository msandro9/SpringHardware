package hr.java.spring.boot.Example.repository;

import hr.java.spring.boot.Example.domain.Hardware;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Repository
@Primary
@AllArgsConstructor
public class HardwareRepositoryImpl implements HardwareRepository {
    private JdbcTemplate jdbcTemplate;

    @Override
    public List<Hardware> getAllHardware() {
        return jdbcTemplate.query("SELECT * FROM HARDWARE", new HardwareMapper());
    }

    @Override
    public Hardware filterHardwareById(int id) {
        try {
            return jdbcTemplate.queryForObject(
                    "SELECT * FROM HARDWARE WHERE ID = ?",
                    new HardwareMapper(),
                    id);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    @Override
    public Integer saveNewHardware(Hardware hardware) {
        final String SQL = "INSERT INTO HARDWARE(NAME, PRICE) VALUES (?, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(SQL, new String[]{"ID"});
            ps.setString(1, hardware.getName());
            ps.setLong(2, hardware.getPrice());
            return ps;
        }, keyHolder);

        return keyHolder.getKey().intValue();
    }

    @Override
    public Optional<Hardware> updateHardware(Hardware hardwareToUpdate, Integer id) {
        final String SQL = "UPDATE HARDWARE SET NAME = ?, PRICE = ? WHERE ID = ?";

        int updatedRows = jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(SQL);
            ps.setString(1, hardwareToUpdate.getName());
            ps.setLong(2, hardwareToUpdate.getPrice());
            ps.setInt(3, id);
            return ps;
        });

        if (updatedRows > 0) {
            return Optional.ofNullable(filterHardwareById(id));
        }
        return Optional.empty();
    }

    @Override
    public boolean deleteArticleById(Integer id) {
        return jdbcTemplate.update("DELETE FROM HARDWARE WHERE ID = ?", id) > 0;
    }

    private static class HardwareMapper implements RowMapper<Hardware> {
        @Override
        public Hardware mapRow(ResultSet rs, int rowNum) throws SQLException {
            Hardware hardware = new Hardware();
            hardware.setId(rs.getLong("id"));
            hardware.setName(rs.getString("name"));
            hardware.setPrice(rs.getLong("price"));
            return hardware;
        }
    }
}
