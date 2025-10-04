package com.ibero.escuelitaibero;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class AlumnoAdapter extends RecyclerView.Adapter<AlumnoAdapter.AlumnoViewHolder> {

    private ArrayList<Alumno> listaAlumnos;

    public AlumnoAdapter(ArrayList<Alumno> listaAlumnos) {
        this.listaAlumnos = listaAlumnos;
    }

    @NonNull
    @Override
    public AlumnoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_alumno, parent, false);
        return new AlumnoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AlumnoViewHolder holder, int position) {
        Alumno alumno = listaAlumnos.get(position);

        holder.textViewMatricula.setText("Matrícula: " + alumno.getMatricula());

        String nombreCompleto = alumno.getNombre() + " " +
                alumno.getApellidoPaterno();
        if (alumno.getApellidoMaterno() != null && !alumno.getApellidoMaterno().isEmpty()) {
            nombreCompleto += " " + alumno.getApellidoMaterno();
        }
        holder.textViewNombre.setText(nombreCompleto);

        holder.textViewFecha.setText("Fecha nacimiento: " + alumno.getFechaNacimiento());

        String sexoText = alumno.getSexo().equals("M") ? "Masculino" : "Femenino";
        holder.textViewSexo.setText("Sexo: " + sexoText);
    }

    @Override
    public int getItemCount() {
        return listaAlumnos.size();
    }

    public static class AlumnoViewHolder extends RecyclerView.ViewHolder {
        TextView textViewMatricula, textViewNombre, textViewFecha, textViewSexo;

        public AlumnoViewHolder(@NonNull View itemView) {
            super(itemView);
            textViewMatricula = itemView.findViewById(R.id.textViewMatricula);
            textViewNombre = itemView.findViewById(R.id.textViewNombre);
            textViewFecha = itemView.findViewById(R.id.textViewFecha);
            textViewSexo = itemView.findViewById(R.id.textViewSexo);
        }
    }
}