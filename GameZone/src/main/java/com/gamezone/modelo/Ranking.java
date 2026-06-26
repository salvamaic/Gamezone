package com.gamezone.modelo;

/**
 * Representa el ranking de un equipo.
 */
public class Ranking {

    private int idRanking;
    private int puntos;
    private int posicion;
    private int idEquipo;

    public Ranking() {
    }

    public Ranking(int idRanking, int puntos,
                   int posicion, int idEquipo) {

        this.idRanking = idRanking;
        this.puntos = puntos;
        this.posicion = posicion;
        this.idEquipo = idEquipo;
    }

    public int getIdRanking() {
        return idRanking;
    }

    public void setIdRanking(int idRanking) {
        this.idRanking = idRanking;
    }

    public int getPuntos() {
        return puntos;
    }

    public void setPuntos(int puntos) {
        this.puntos = puntos;
    }

    public int getPosicion() {
        return posicion;
    }

    public void setPosicion(int posicion) {
        this.posicion = posicion;
    }

    public int getIdEquipo() {
        return idEquipo;
    }

    public void setIdEquipo(int idEquipo) {
        this.idEquipo = idEquipo;
    }

    @Override
    public String toString() {
        return "Ranking{" +
                "idRanking=" + idRanking +
                ", puntos=" + puntos +
                ", posicion=" + posicion +
                ", idEquipo=" + idEquipo +
                '}';
    }
}