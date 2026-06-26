package com.gamezone.modelo;

/**
 * Clase que representa a un usuario del sistema.
 * Un usuario puede ser Administrador o Jugador.
 */
public class Usuario {

    // ==========================
    // ATRIBUTOS
    // ==========================

    private int idUsuario;
    private String nombre;
    private String apellido;
    private String correo;
    private String password;
    private String rol;

    // ==========================
    // CONSTRUCTOR VACÍO
    // ==========================

    public Usuario() {
    }

    // ==========================
    // CONSTRUCTOR COMPLETO
    // ==========================

    public Usuario(int idUsuario, String nombre, String apellido,
                   String correo, String password, String rol) {

        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = correo;
        this.password = password;
        this.rol = rol;
    }

    // ==========================
    // GETTERS
    // ==========================

    public int getIdUsuario() {
        return idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getCorreo() {
        return correo;
    }

    public String getPassword() {
        return password;
    }

    public String getRol() {
        return rol;
    }

    // ==========================
    // SETTERS
    // ==========================

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    // ==========================
    // MÉTODO toString()
    // ==========================

    @Override
    public String toString() {
        return "Usuario{" +
                "idUsuario=" + idUsuario +
                ", nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", correo='" + correo + '\'' +
                ", rol='" + rol + '\'' +
                '}';
    }
}