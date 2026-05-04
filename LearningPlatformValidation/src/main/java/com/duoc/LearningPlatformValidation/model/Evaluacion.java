package com.duoc.LearningPlatformValidation.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;

// Modelo de Evaluación
@Entity
@Table(name = "evaluaciones")   
public class Evaluacion {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long cursoId;
    private String nombre;
    private int puntajeMaximo;
    private LocalDate fechaAplicacion;

    // Getters y Setters
    public Long getId() { 
        return id; 
    }
    public void setId(Long id) {
        this.id = id; 
    }

    public Long getCursoId() {
        return cursoId; 
    }
    
    public void setCursoId(Long cursoId) {
        this.cursoId = cursoId; 
    }

    public String getNombre() {
        return nombre; 
    }

    public void setNombre(String nombre) {
        this.nombre = nombre; 
    }

    public int getPuntajeMaximo() {
        return puntajeMaximo; 
    }

    public void setPuntajeMaximo(int puntajeMaximo) {
        this.puntajeMaximo = puntajeMaximo; 
    }

    public LocalDate getFechaAplicacion() {
        return fechaAplicacion; 
    }

    public void setFechaAplicacion(LocalDate fechaAplicacion) {
        this.fechaAplicacion = fechaAplicacion; 
    }
}