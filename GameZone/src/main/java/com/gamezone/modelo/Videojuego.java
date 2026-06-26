package com.gamezone.modelo;

/**
 * Clase que representa un videojuego.
 */
public class Videojuego {

    private int idVideojuego;
    private String nombre;
    private String genero;
    private String plataforma;

    public Videojuego() {
    }

    public Videojuego(int idVideojuego, String nombre, String genero, String plataforma) {
        this.idVideojuego = idVideojuego;
        this.nombre = nombre;
        this.genero = genero;
        this.plataforma = plataforma;
    }

    public int getIdVideojuego() {
        return idVideojuego;
    }

    public void setIdVideojuego(int idVideojuego) {
        this.idVideojuego = idVideojuego;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    @Override
    public String toString() {
        return nombre;
    }
}