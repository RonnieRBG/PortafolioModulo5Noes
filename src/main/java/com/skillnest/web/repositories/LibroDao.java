package com.skillnest.web.repositories;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.skillnest.web.models.Libro;

import com.skillnest.web.rowmappers.LibroRowMapper;


@Repository
public class LibroDao {
	
	@Autowired
    private JdbcTemplate jdbcTemplate;
	
	 // INSERTAR LIBRO
    public int insertar(Libro libro) {
        String sql = "INSERT INTO libros (titulo, anioPublicacion) VALUES (?, ?)";
        return jdbcTemplate.update(sql, libro.getTitulo(), libro.getAnioPublicacion());
    }

    	//CONSULTAR TODOS LOS LIBROS
    public List<Libro> obtenerTodos() {
        String sql = "SELECT * FROM libros";
        return jdbcTemplate.query(sql, new LibroRowMapper());
    }
     
    //CONSULTAR POR ANIO
    public Libro obtenerPorAnio(Long anioPublicacion) {
        String sql = "SELECT * FROM libros WHERE anioPublicacion = ?";
        return jdbcTemplate.queryForObject(sql, new LibroRowMapper(), anioPublicacion);
    }
    
    //ACTUALIZAR TITULO
    public int actualizar(Libro libro) {
        String sql = "UPDATE Libros SET titulo = ?, WHERE id = ?";
        return jdbcTemplate.update(sql, libro.getTitulo(),libro.getId());
    }

    //ELIMINAR 
    public int eliminar(Long id) {
        String sql = "DELETE FROM Libros WHERE id = ?";
        return jdbcTemplate.update(sql, id);
    }
}



