package com.example.loginconpojo;

import java.io.Serializable;

public class Usuario implements Serializable {
    private String nombre;
    private String password;
    private String correo;
    private int telf;



    public Usuario() {
    }

    public Usuario(String nombre, String password, String correo, int telf) {
        this.nombre = nombre;
        this.password = password;
        this.correo = correo;
        this.telf = telf;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public int getTelf() {
        return telf;
    }

    public void setTelf(int telf) {
        this.telf = telf;
    }
}
