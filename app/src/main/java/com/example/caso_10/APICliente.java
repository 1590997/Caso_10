package com.example.caso_10; // Asegúrate de que coincida con tu paquete

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class APICliente {
    // La dirección del servidor del profesor
    private static final String BASE_URL = "http://192.168.18.22/web_senati/api/";
    private static Retrofit RT = null;

    public static Retrofit getCliente() {
        if (RT == null) {
            RT = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return RT;
    }
}