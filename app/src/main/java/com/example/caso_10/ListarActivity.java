package com.example.caso_10;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ListarActivity extends AppCompatActivity {

    private RecyclerView rv_alumno;
    private TextView lbl_regresar;
    private ProgressBar pb_carga;
    private AlumnoAdaptador adp;
    private AlumnoAPI alu_api = APICliente.getCliente().create(AlumnoAPI.class);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_listar);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 1. Vincular controles
        rv_alumno = findViewById(R.id.rv_alumno);
        lbl_regresar = findViewById(R.id.lbl_regresar);
        pb_carga = findViewById(R.id.pb_carga);

        // 2. Configurar el RecyclerView
        rv_alumno.setLayoutManager(new LinearLayoutManager(this));

        // 3. Llamada a la API para traer la lista de alumnos
        pb_carga.setVisibility(View.VISIBLE); // Mostrar carga

        alu_api.Listar().enqueue(new Callback<List<Alumno>>() {
            @Override
            public void onResponse(Call<List<Alumno>> call, Response<List<Alumno>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    pb_carga.setVisibility(View.GONE); // Ocultar carga

                    // Inicializamos el adaptador con los datos recibidos
                    adp = new AlumnoAdaptador(response.body());
                    rv_alumno.setAdapter(adp);
                }
            }

            @Override
            public void onFailure(Call<List<Alumno>> call, Throwable t) {
                pb_carga.setVisibility(View.GONE);
                Log.e("Error", t.getMessage());
            }
        });

        // 4. Configurar el botón REGRESAR
        lbl_regresar.setOnClickListener(view -> {
            Intent menu = new Intent(this, MainActivity.class);
            // Estas banderas sirven para que no se amontonen las pantallas en el historial
            menu.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(menu);
        });
    }
}