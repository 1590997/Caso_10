package com.example.caso_10;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface AlumnoAPI {

    // 1. Listar: Trae a todos los alumnos
    @GET("alumno.php")
    Call<List<Alumno>> Listar();

    // 2. Consultar: Busca un alumno específico por su código
    @GET("alumno.php/{cod_alu}")
    Call<Alumno> Consultar(@Path("cod_alu") String cod_alu);

    // 3. Registrar: Envía un nuevo alumno al servidor
    @POST("alumno.php")
    Call<Void> Registrar(@Body Alumno alumno);

    // 4. Editar: Actualiza los datos de un alumno existente
    @PUT("alumno.php")
    Call<Void> Editar(@Body Alumno alumno);

    // 5. Borrar: Elimina un alumno usando su código
    @DELETE("alumno.php/{cod_alu}")
    Call<Void> Borrar(@Path("cod_alu") String cod_alu);
}