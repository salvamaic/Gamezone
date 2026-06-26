package com.gamezone.modelo;

/**
 * Clase que representa a un jugador registrado en el sistema.
 * Cada jugador pertenece a un usuario.
 */
public class Jugador {

    // ==========================
    // ATRIBUTOS
    // ==========================

    private int idJugador;
    private String nickname;
    private int nivel;
    private int puntos;
    private int idUsuario;

    // ==========================
    // CONSTRUCTOR VACÍO
    // ==========================

    public Jugador() {
    }

    // ==========================
    // CONSTRUCTOR COMPLETO
    // ==========================

    public Jugador(int idJugador, String nickname, int nivel, int puntos, int idUsuario) {
        this.idJugador = idJugador;
        this.nickname = nickname;
        this.nivel = nivel;
        this.puntos = puntos;
        this.idUsuario = idUsuario;
    }

    // ==========================
    // GETTERS
    // ==========================

    public int getIdJugador() {
        return idJugador;
    }

    public String getNickname() {
        return nickname;
    }

    public int getNivel() {
        return nivel;
    }

    public int getPuntos() {
        return puntos;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    // ==========================
    // SETTERS
    // ==========================

    public void setIdJugador(int idJugador) {
        this.idJugador = idJugador;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public void setPuntos(int puntos) {
        this.puntos = puntos;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    // ==========================
    // MÉTODO toString()
    // ==========================

    @Override
    public String toString() {
        return "Jugador{" +
                "idJugador=" + idJugador +
                ", nickname='" + nickname + '\'' +
                ", nivel=" + nivel +
                ", puntos=" + puntos +
                ", idUsuario=" + idUsuario +
                '}';
    }

}