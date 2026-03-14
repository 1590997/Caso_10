package com.example.caso_10;

public class Distrito {
    private String codigo_distrito;
    private String nombre_distrito;

    public Distrito() {}

    public Distrito(String codigo_distrito, String nombre_distrito) {
        this.codigo_distrito = codigo_distrito;
        this.nombre_distrito = nombre_distrito;
    }

    public String getCodigoDistrito() { return codigo_distrito; }
    public void setCodigoDistrito(String codigo_distrito) { this.codigo_distrito = codigo_distrito; }

    public String getNombreDistrito() { return nombre_distrito; }
    public void setNombreDistrito(String nombre_distrito) { this.nombre_distrito = nombre_distrito; }

    // Este método es vital para que el Spinner muestre el NOMBRE del distrito
    @Override
    public String toString() {
        return nombre_distrito;
    }
}