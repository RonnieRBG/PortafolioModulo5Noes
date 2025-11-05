package com.skillnest.web.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "libros")
public class Libro {
	
	

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	 @Column(nullable = false)
	public String titulo;
	 
	 @Column(nullable = false)
	 public Long anioPublicacion;
	
	  @ManyToOne
	  @JoinColumn(name = "autor_id")
	    private Autor autor;
	
	public Libro() {
		super();
	}
	
	public Libro(Long id, String titulo, Long anioPublicacion) {
		super();
		this.id = id;
		this.titulo = titulo;
		this.anioPublicacion = anioPublicacion;
	}
	

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public Long getAnioPublicacion() {
		return anioPublicacion;
	}

	public void setAnioPublicacion(Long anioPublicacion) {
		this.anioPublicacion = anioPublicacion;
	}


}


