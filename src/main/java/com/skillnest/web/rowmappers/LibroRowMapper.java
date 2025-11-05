package com.skillnest.web.rowmappers;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.skillnest.web.models.Libro;


public class LibroRowMapper implements RowMapper<Libro> {
    @Override
    public Libro mapRow(ResultSet rs, int rowNum) throws SQLException {
        Libro libro = new Libro();
        libro.setId ((long) rs.getInt("id"));
        libro.setTitulo(rs.getString("titulo"));
        libro.setAnioPublicacion((long) rs.getInt("anioPublicacion"));
        return libro;
    }
}