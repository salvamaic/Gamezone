package com.gamezone.modelo;

/**
 * Relación entre Equipo y Jugador.
 */
public class EquipoJugador {

    private int idEquipoJugador;
    private int idEquipo;
    private int idJugador;

    public EquipoJugador() {
    }

    public EquipoJugador(int idEquipoJugador, int idEquipo, int idJugador) {
        this.idEquipoJugador = idEquipoJugador;
        this.idEquipo = idEquipo;
        this.idJugador = idJugador;
    }

    public int getIdEquipoJugador() {
        return idEquipoJugador;
    }

    public void setIdEquipoJugador(int idEquipoJugador) {
        this.idEquipoJugador = idEquipoJugador;
    }

    public int getIdEquipo() {
        return idEquipo;
    }

    public void setIdEquipo(int idEquipo) {
        this.idEquipo = idEquipo;
    }

    public int getIdJugador() {
        return idJugador;
    }

    public void setIdJugador(int idJugador) {
        this.idJugador = idJugador;
    }

    @Override
    public String toString() {
        return "EquipoJugador{" +
                "idEquipoJugador=" + idEquipoJugador +
                ", idEquipo=" + idEquipo +
                ", idJugador=" + idJugador +
                '}';
    }
}