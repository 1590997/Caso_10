package com.example.caso_10;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface DistritoAPI {

    // Trae la lista completa de distritos para el Spinner
    @GET("distrito.php")
    Call<List<Distrito>> Listar();

    // Busca un distrito por su código
    @GET("distrito.php/{cod_dis}")
    Call<Distrito> Consultar(@Path("cod_dis") String cod_dis);
}