package com.excursion.autobus.repository;

import com.excursion.autobus.model.Autobus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AutobusRepository {

    @Autowired
    private JdbcTemplate jdbc;

    public List<Autobus> findAll() {
        return jdbc.query("SELECT * FROM TBL_AUTOBUS", (rs, rowNum) -> {
            Autobus a = new Autobus();
            a.setIdAutobus(rs.getLong("ID_AUTOBUS"));
            a.setPlaca(rs.getString("PLACA"));
            a.setCapacidad(rs.getInt("CAPACIDAD"));
            return a;
        });
    }

    public Autobus findById(Long id) {
        return jdbc.queryForObject("SELECT * FROM TBL_AUTOBUS WHERE ID_AUTOBUS = ?",
            new Object[]{id},
            (rs, rowNum) -> {
                Autobus a = new Autobus();
                a.setIdAutobus(rs.getLong("ID_AUTOBUS"));
                a.setPlaca(rs.getString("PLACA"));
                a.setCapacidad(rs.getInt("CAPACIDAD"));
                return a;
            });
    }

    public void save(Autobus a) {
        jdbc.update("INSERT INTO TBL_AUTOBUS (PLACA, CAPACIDAD) VALUES (?, ?)",
            a.getPlaca(), a.getCapacidad());
    }

    public void update(Autobus a) {
        jdbc.update("UPDATE TBL_AUTOBUS SET PLACA = ?, CAPACIDAD = ? WHERE ID_AUTOBUS = ?",
            a.getPlaca(), a.getCapacidad(), a.getIdAutobus());
    }

    public void delete(Long id) {
        jdbc.update("DELETE FROM TBL_AUTOBUS WHERE ID_AUTOBUS = ?", id);
    }
}