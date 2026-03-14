package com.example.caso_10; // Asegúrate de que este sea tu paquete real

public class Alumno {
    // 1. Atributos privados (Deben coincidir con los nombres en tu base de datos/JSON)
    private String codigo_alumno, nombre, apellido, numero_dni;
    private String genero, direccion, correo_electronico, alumno_codigo_distrito, distrito;

    // 2. Constructor vacío (Obligatorio para que Retrofit funcione)
    public Alumno() { }

    // 3. Constructor con parámetros
    public Alumno(String cod_alu, String nom, String ape, String num_dni, String gen, String dir, String ce, String cod_dis, String nom_dis) {
        this.codigo_alumno = cod_alu;
        this.nombre = nom;
        this.apellido = ape;
        this.numero_dni = num_dni;
        this.genero = gen;
        this.direccion = dir;
        this.correo_electronico = ce;
        this.alumno_codigo_distrito = cod_dis;
        this.distrito = nom_dis;
    }

    // 4. Métodos Getter y Setter
    public String getCodigoAlumno() { return this.codigo_alumno; }
    public void setCodigoAlumno(String cod_alu) { this.codigo_alumno = cod_alu; }

    public String getNombre() { return this.nombre; }
    public void setNombre(String nom) { this.nombre = nom; }

    public String getApellido() { return this.apellido; }
    public void setApellido(String ape) { this.apellido = ape; }

    public String getNumeroDNI() { return this.numero_dni; }
    public void setNumeroDNI(String num_dni) { this.numero_dni = num_dni; }

    public String getGenero() { return this.genero; }
    public void setGenero(String gen) { this.genero = gen; }

    public String getDireccion() { return this.direccion; }
    public void setDireccion(String dir) { this.direccion = dir; }

    public String getCorreoElectronico() { return this.correo_electronico; }
    public void setCorreoElectronico(String ce) { this.correo_electronico = ce; }

    public String getAlumnoCodigoDistrito() { return this.alumno_codigo_distrito; }
    public void setAlumnoCodigoDistrito(String cod_dis) { this.alumno_codigo_distrito = cod_dis; }

    // Métodos especiales que pide el profe
    public String getAlumno() { return this.nombre + " " + this.apellido; }
    public String getDistrito() { return this.distrito; }
}