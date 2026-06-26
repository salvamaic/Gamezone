package com.gamezone.modelo;

import java.time.LocalDate;

/**
 * Clase que representa un torneo.
 */
public class Torneo {

    private int idTorneo;
    private String nombre;
    private LocalDate fechaInicio;
    private double premio;
    private String estado;
    private int idVideojuego;

    public Torneo() {
    }

    public Torneo(int idTorneo, String nombre, LocalDate fechaInicio,
                  double premio, String estado, int idVideojuego) {
        this.idTorneo = idTorneo;
        this.nombre = nombre;
        this.fechaInicio = fechaInicio;
        this.premio = premio;
        this.estado = estado;
        this.idVideojuego = idVideojuego;
    }

    public int getIdTorneo() {
        return idTorneo;
    }

    public void setIdTorneo(int idTorneo) {
        this.idTorneo = idTorneo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public double getPremio() {
        return premio;
    }

    public void setPremio(double premio) {
        this.premio = premio;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public int getIdVideojuego() {
        return idVideojuego;
    }

    public void setIdVideojuego(int idVideojuego) {
        this.idVideojuego = idVideojuego;
    }

    @Override
    public String toString() {
        return nombre;
    }
}