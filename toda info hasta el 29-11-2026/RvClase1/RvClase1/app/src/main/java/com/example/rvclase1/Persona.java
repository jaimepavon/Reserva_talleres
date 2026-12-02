package com.example.rvclase1;

public class Persona {

    String nombre;
    String ciudad;
    int edad;
    int imagen;

    public Persona() {
    }

    public Persona(String nombre, String ciudad, int edad, int imagen) {
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.edad = edad;
        this.imagen = imagen;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public int getImagen() {
        return imagen;
    }

    public void setImagen(int imagen) {
        this.imagen = imagen;
    }
}
