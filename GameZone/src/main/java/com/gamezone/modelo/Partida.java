package com.gamezone.modelo;

import java.time.LocalDate;

/**
 * Representa una partida de un torneo.
 */
public class Partida {

    private int idPartida;
    private LocalDate fechaPartida;
    private int equipo1;
    private int equipo2;
    private int ganador;
    private int idTorneo;

    public Partida() {
    }

    public Partida(int idPartida, LocalDate fechaPartida,
                   int equipo1, int equipo2,
                   int ganador, int idTorneo) {

        this.idPartida = idPartida;
        this.fechaPartida = fechaPartida;
        this.equipo1 = equipo1;
        this.equipo2 = equipo2;
        this.ganador = ganador;
        this.idTorneo = idTorneo;
    }

    public int getIdPartida() {
        return idPartida;
    }

    public void setIdPartida(int idPartida) {
        this.idPartida = idPartida;
    }

    public LocalDate getFechaPartida() {
        return fechaPartida;
    }

    public void setFechaPartida(LocalDate fechaPartida) {
        this.fechaPartida = fechaPartida;
    }

    public int getEquipo1() {
        return equipo1;
    }

    public void setEquipo1(int equipo1) {
        this.equipo1 = equipo1;
    }

    public int getEquipo2() {
        return equipo2;
    }

    public void setEquipo2(int equipo2) {
        this.equipo2 = equipo2;
    }

    public int getGanador() {
        return ganador;
    }

    public void setGanador(int ganador) {
        this.ganador = ganador;
    }

    public int getIdTorneo() {
        return idTorneo;
    }

    public void setIdTorneo(int idTorneo) {
        this.idTorneo = idTorneo;
    }

    @Override
    public String toString() {
        return "Partida{" +
                "idPartida=" + idPartida +
                ", fechaPartida=" + fechaPartida +
                ", equipo1=" + equipo1 +
                ", equipo2=" + equipo2 +
                ", ganador=" + ganador +
                ", idTorneo=" + idTorneo +
                '}';
    }
}