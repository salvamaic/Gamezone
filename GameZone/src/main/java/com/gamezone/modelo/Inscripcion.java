package com.gamezone.modelo;

import java.time.LocalDate;

/**
 * Representa la inscripción de un equipo a un torneo.
 */
public class Inscripcion {

    private int idInscripcion;
    private LocalDate fechaInscripcion;
    private int idEquipo;
    private int idTorneo;

    public Inscripcion() {
    }

    public Inscripcion(int idInscripcion, LocalDate fechaInscripcion,
                       int idEquipo, int idTorneo) {
        this.idInscripcion = idInscripcion;
        this.fechaInscripcion = fechaInscripcion;
        this.idEquipo = idEquipo;
        this.idTorneo = idTorneo;
    }

    public int getIdInscripcion() {
        return idInscripcion;
    }

    public void setIdInscripcion(int idInscripcion) {
        this.idInscripcion = idInscripcion;
    }

    public LocalDate getFechaInscripcion() {
        return fechaInscripcion;
    }

    public void setFechaInscripcion(LocalDate fechaInscripcion) {
        this.fechaInscripcion = fechaInscripcion;
    }

    public int getIdEquipo() {
        return idEquipo;
    }

    public void setIdEquipo(int idEquipo) {
        this.idEquipo = idEquipo;
    }

    public int getIdTorneo() {
        return idTorneo;
    }

    public void setIdTorneo(int idTorneo) {
        this.idTorneo = idTorneo;
    }

    @Override
    public String toString() {
        return "Inscripcion{" +
                "idInscripcion=" + idInscripcion +
                ", fechaInscripcion=" + fechaInscripcion +
                ", idEquipo=" + idEquipo +
                ", idTorneo=" + idTorneo +
                '}';
    }
}