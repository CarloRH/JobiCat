package com.example.agentetarea.models;

import java.util.Date;

public class Hobby {
    private long id;
    private String nombre;
    private String nivelDificultad;
    private Date fechaRegistro;

    public Hobby() {
        this.fechaRegistro = new Date();
    }

    public Hobby(String nombre, String nivelDificultad) {
        this.nombre = nombre;
        this.nivelDificultad = nivelDificultad;
        this.fechaRegistro = new Date();
    }

    // Getters y Setters
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNivelDificultad() {
        return nivelDificultad;
    }

    public void setNivelDificultad(String nivelDificultad) {
        this.nivelDificultad = nivelDificultad;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
}
