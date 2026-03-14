package com.example.caso_10;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface APIService {

    // 1. Método para Listar (Traer todos los alumnos)
    @GET("listar.php")
    Call<List<Alumno>> getAlumnos();

    // 2. Método para Guardar (Insertar)
    @POST("insertar.php")
    Call<Void> guardarAlumno(@Body Alumno alumno);

    // 3. Método para Buscar por Código
    @GET("buscar.php")
    Call<Alumno> buscarAlumno(@Query("codigo") String codigo);

    // 4. Método para Editar
    @POST("editar.php")
    Call<Void> editarAlumno(@Body Alumno alumno);

    // 5. Método para Eliminar
    @POST("eliminar.php")
    Call<Void> eliminarAlumno(@Query("codigo") String codigo);
}