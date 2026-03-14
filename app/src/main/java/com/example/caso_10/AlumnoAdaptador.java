package com.example.caso_10;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class AlumnoAdaptador extends RecyclerView.Adapter<AlumnoAdaptador.ViewHolder> {

    private List<Alumno> arr_alumno;

    // El Constructor: Recibe la lista de alumnos desde ListarActivity
    public AlumnoAdaptador(List<Alumno> arr) {
        this.arr_alumno = arr;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflamos (cargamos) el diseño reg_alumno para cada fila
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.reg_alumno, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        // Obtenemos el alumno de la posición actual
        Alumno alumno = arr_alumno.get(position);

        // Pasamos los datos del objeto Alumno a los TextViews del diseño
        holder.lbl_cod.setText("Cód. " + alumno.getCodigoAlumno());
        holder.lbl_alumno.setText("Alumno: " + alumno.getAlumno());
        holder.lbl_num_dni.setText("Núm. DNI: " + alumno.getNumeroDNI());
        holder.lbl_distrito.setText("Distrito: " + alumno.getDistrito());
    }

    @Override
    public int getItemCount() {
        return arr_alumno.size(); // Indica cuántos alumnos hay en total
    }

    // Clase interna ViewHolder: Mantiene las referencias de los TextViews
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView lbl_cod, lbl_alumno, lbl_num_dni, lbl_distrito;

        public ViewHolder(View view_alumno) {
            super(view_alumno);
            // Vinculamos los IDs de reg_alumno.xml
            lbl_cod = view_alumno.findViewById(R.id.lbl_cod);
            lbl_alumno = view_alumno.findViewById(R.id.lbl_alumno);
            lbl_num_dni = view_alumno.findViewById(R.id.lbl_num_dni);
            lbl_distrito = view_alumno.findViewById(R.id.lbl_distrito);
        }
    }
}