package com.gamezone.modelo;

import java.time.LocalDate;

/**
 * Clase que representa un equipo.
 */
public class Equipo {

    private int idEquipo;
    private String nombreEquipo;
    private LocalDate fechaCreacion;

    public Equipo() {
    }

    public Equipo(int idEquipo, String nombreEquipo, LocalDate fechaCreacion) {
        this.idEquipo = idEquipo;
        this.nombreEquipo = nombreEquipo;
        this.fechaCreacion = fechaCreacion;
    }

    public int getIdEquipo() {
        return idEquipo;
    }

    public void setIdEquipo(int idEquipo) {
        this.idEquipo = idEquipo;
    }

    public String getNombreEquipo() {
        return nombreEquipo;
    }

    public void setNombreEquipo(String nombreEquipo) {
        this.nombreEquipo = nombreEquipo;
    }

    public LocalDate getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDate fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    @Override
    public String toString() {
        return nombreEquipo;
    }
}