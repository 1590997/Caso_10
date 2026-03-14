package com.example.caso_10;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private ImageButton btn_nuevo, btn_guardar, btn_buscar, btn_editar, btn_borrar;
    private EditText txt_codigo, txt_nombre, txt_apellido, txt_numero_dni, txt_direccion, txt_correo_electronico;
    private RadioGroup rg_genero;
    private RadioButton rbt_femenino, rbt_masculino;
    private Spinner sp_distrito;
    private TextView lbl_listar, lbl_cerrar;

    private List<Distrito> arr_distrito;
    private AlumnoAPI alu_api = APICliente.getCliente().create(AlumnoAPI.class);
    private DistritoAPI dis_api = APICliente.getCliente().create(DistritoAPI.class);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 1. Vincular controles
        btn_nuevo = findViewById(R.id.btn_nuevo);
        btn_guardar = findViewById(R.id.btn_guardar);
        btn_buscar = findViewById(R.id.btn_buscar);
        btn_editar = findViewById(R.id.btn_editar);
        btn_borrar = findViewById(R.id.btn_borrar);

        txt_codigo = findViewById(R.id.txt_codigo);
        txt_nombre = findViewById(R.id.txt_nombre);
        txt_apellido = findViewById(R.id.txt_apellido);
        txt_numero_dni = findViewById(R.id.txt_numero_dni);
        txt_direccion = findViewById(R.id.txt_direccion);
        txt_correo_electronico = findViewById(R.id.txt_correo_electronico);

        sp_distrito = findViewById(R.id.sp_distrito);
        rg_genero = findViewById(R.id.rg_genero);
        rbt_femenino = findViewById(R.id.rbt_femenino);
        rbt_masculino = findViewById(R.id.rbt_masculino);

        lbl_listar = findViewById(R.id.lbl_listar);
        lbl_cerrar = findViewById(R.id.lbl_cerrar);

        // 2. Cargar datos iniciales
        ListarDistrito();

        // 3. Configurar eventos de botones (TODOS DENTRO DE onCreate)

        btn_nuevo.setOnClickListener(view -> Limpiar());

        btn_guardar.setOnClickListener(view -> Grabar(1));

        btn_editar.setOnClickListener(view -> Grabar(2));

        btn_buscar.setOnClickListener(view -> {
            String cod_alu = txt_codigo.getText().toString();
            if (cod_alu.isEmpty()) {
                Toast.makeText(this, "Escriba un código", Toast.LENGTH_SHORT).show();
            } else {
                alu_api.Consultar(cod_alu).enqueue(new Callback<Alumno>() {
                    @Override
                    public void onResponse(Call<Alumno> call, Response<Alumno> response) {
                        if (response.isSuccessful() && response.body() != null) {
                            Alumno alumno = response.body();
                            txt_nombre.setText(alumno.getNombre());
                            txt_apellido.setText(alumno.getApellido());
                            txt_numero_dni.setText(alumno.getNumeroDNI());
                            if (alumno.getGenero().equals("F")) rbt_femenino.setChecked(true);
                            else if (alumno.getGenero().equals("M")) rbt_masculino.setChecked(true);
                            txt_direccion.setText(alumno.getDireccion());

                            // Seleccionar distrito en Spinner
                            if (sp_distrito.getAdapter() != null) {
                                ArrayAdapter adp = (ArrayAdapter) sp_distrito.getAdapter();
                                int p = adp.getPosition(alumno.getDistrito());
                                sp_distrito.setSelection(p);
                            }
                            txt_correo_electronico.setText(alumno.getCorreoElectronico());
                        } else {
                            Toast.makeText(MainActivity.this, "No encontrado", Toast.LENGTH_SHORT).show();
                            Limpiar();
                        }
                    }
                    @Override
                    public void onFailure(Call<Alumno> call, Throwable t) { Log.e("Error", t.getMessage()); }
                });
            }
        });

        btn_borrar.setOnClickListener(view -> {
            String cod_alu = txt_codigo.getText().toString();
            if (cod_alu.isEmpty()) {
                Toast.makeText(this, "Escriba un código", Toast.LENGTH_SHORT).show();
            } else {
                new AlertDialog.Builder(this)
                        .setTitle("Confirmar")
                        .setMessage("¿Desea borrar este registro?")
                        .setPositiveButton("Si", (dialog, id) -> {
                            alu_api.Borrar(cod_alu).enqueue(new Callback<Void>() {
                                @Override
                                public void onResponse(Call<Void> call, Response<Void> response) {
                                    if (response.isSuccessful()) {
                                        Toast.makeText(MainActivity.this, "Borrado", Toast.LENGTH_SHORT).show();
                                        Limpiar();
                                    }
                                }
                                @Override
                                public void onFailure(Call<Void> call, Throwable t) { Log.e("Error", t.getMessage()); }
                            });
                        })
                        .setNegativeButton("No", null)
                        .show();
            }
        });

        lbl_listar.setOnClickListener(view -> {
            startActivity(new Intent(this, ListarActivity.class));
        });

        lbl_cerrar.setOnClickListener(view -> {
            finishAffinity();
            System.exit(0);
        });
    }

    // --- MÉTODOS DE APOYO (FUERA de onCreate) ---

    private void ListarDistrito() {
        dis_api.Listar().enqueue(new Callback<List<Distrito>>() {
            @Override
            public void onResponse(Call<List<Distrito>> call, Response<List<Distrito>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    arr_distrito = response.body();
                    ArrayList<String> nombres = new ArrayList<>();
                    nombres.add("[Seleccione distrito]");
                    for (Distrito d : arr_distrito) nombres.add(d.getNombreDistrito());

                    ArrayAdapter<String> adp = new ArrayAdapter<>(MainActivity.this, R.layout.lista, nombres);
                    sp_distrito.setAdapter(adp);
                }
            }
            @Override
            public void onFailure(Call<List<Distrito>> call, Throwable t) { Log.e("Error", t.getMessage()); }
        });
    }

    private void Grabar(int tipo) {
        String cod = txt_codigo.getText().toString();
        String nom = txt_nombre.getText().toString();
        String ape = txt_apellido.getText().toString();
        String dni = txt_numero_dni.getText().toString();
        String gen = rbt_femenino.isChecked() ? "F" : (rbt_masculino.isChecked() ? "M" : "");
        String dir = txt_direccion.getText().toString();
        String mail = txt_correo_electronico.getText().toString();

        int pos = sp_distrito.getSelectedItemPosition() - 1;
        if (pos < 0 || cod.isEmpty() || nom.isEmpty()) {
            Toast.makeText(this, "Complete los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        String cod_dis = arr_distrito.get(pos).getCodigoDistrito();
        Alumno alu = new Alumno(cod, nom, ape, dni, gen, dir, mail, cod_dis, "");

        Callback<Void> cb = new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(MainActivity.this, "Operación exitosa", Toast.LENGTH_SHORT).show();
                    Limpiar();
                } else {
                    Toast.makeText(MainActivity.this, "Error en la operación", Toast.LENGTH_SHORT).show();
                }
            }
            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Log.e("Error", t.getMessage());
            }
        };

        if (tipo == 1) {
            alu_api.Registrar(alu).enqueue(cb);
        } else {
            alu_api.Editar(alu).enqueue(cb);
        }
    } // CIERRA EL MÉTODO GRABAR

    private void Limpiar() {
        txt_codigo.setText("");
        txt_nombre.setText("");
        txt_apellido.setText("");
        txt_numero_dni.setText("");
        rg_genero.clearCheck();
        txt_direccion.setText("");
        sp_distrito.setSelection(0);
        txt_correo_electronico.setText("");
        txt_codigo.requestFocus();
    } // CIERRA EL MÉTODO LIMPIAR

} // CIERRA LA CLASE MAINACTIVITY