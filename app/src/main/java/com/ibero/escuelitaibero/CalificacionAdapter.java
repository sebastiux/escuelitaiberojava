package com.ibero.escuelitaibero;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;

public class CalificacionAdapter extends RecyclerView.Adapter<CalificacionAdapter.CalificacionViewHolder> {

    private ArrayList<Calificacion> listaCalificaciones;
    private DataManager dataManager;
    private HashMap<Integer, String> nombresAlumnos;
    private HashMap<String, String> nombresMaterias;

    public CalificacionAdapter(ArrayList<Calificacion> listaCalificaciones, DataManager dataManager) {
        this.listaCalificaciones = listaCalificaciones;
        this.dataManager = dataManager;
        cargarNombres();
    }

    private void cargarNombres() {
        // Crear mapas para convertir IDs a nombres
        nombresAlumnos = new HashMap<>();
        nombresMaterias = new HashMap<>();

        // Cargar nombres de alumnos
        ArrayList<Alumno> alumnos = dataManager.leerAlumnos();
        for (Alumno alumno : alumnos) {
            String nombreCompleto = alumno.getNombre() + " " + alumno.getApellidoPaterno();
            if (alumno.getApellidoMaterno() != null && !alumno.getApellidoMaterno().isEmpty()) {
                nombreCompleto += " " + alumno.getApellidoMaterno();
            }
            nombresAlumnos.put(alumno.getMatricula(), nombreCompleto);
        }

        // Cargar nombres de materias
        ArrayList<Materia> materias = dataManager.leerMaterias();
        for (Materia materia : materias) {
            nombresMaterias.put(materia.getClave(), materia.getNombre());
        }
    }

    @NonNull
    @Override
    public CalificacionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_calificacion, parent, false);
        return new CalificacionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CalificacionViewHolder holder, int position) {
        Calificacion calificacion = listaCalificaciones.get(position);

        // Obtener el nombre del alumno
        String nombreAlumno = nombresAlumnos.get(calificacion.getAlumno());
        if (nombreAlumno == null) {
            nombreAlumno = "Alumno #" + calificacion.getAlumno();
        }
        holder.textViewAlumno.setText(nombreAlumno);

        // Obtener el nombre de la materia
        String nombreMateria = nombresMaterias.get(calificacion.getMateria());
        if (nombreMateria == null) {
            nombreMateria = calificacion.getMateria();
        }
        holder.textViewMateria.setText(calificacion.getMateria() + " - " + nombreMateria);

        // Mostrar calificación con color según el valor
        float cal = calificacion.getCalificacion();
        holder.textViewCalificacion.setText(String.format("%.1f", cal));

        // Cambiar color según la calificación
        if (cal >= 9.0) {
            holder.textViewCalificacion.setTextColor(
                    holder.itemView.getContext().getColor(android.R.color.holo_green_dark));
            holder.textViewEstatus.setText("Excelente");
            holder.textViewEstatus.setTextColor(
                    holder.itemView.getContext().getColor(android.R.color.holo_green_dark));
        } else if (cal >= 8.0) {
            holder.textViewCalificacion.setTextColor(
                    holder.itemView.getContext().getColor(android.R.color.holo_blue_dark));
            holder.textViewEstatus.setText("Muy Bien");
            holder.textViewEstatus.setTextColor(
                    holder.itemView.getContext().getColor(android.R.color.holo_blue_dark));
        } else if (cal >= 6.0) {
            holder.textViewCalificacion.setTextColor(
                    holder.itemView.getContext().getColor(android.R.color.holo_orange_dark));
            holder.textViewEstatus.setText("Aprobado");
            holder.textViewEstatus.setTextColor(
                    holder.itemView.getContext().getColor(android.R.color.holo_orange_dark));
        } else {
            holder.textViewCalificacion.setTextColor(
                    holder.itemView.getContext().getColor(android.R.color.holo_red_dark));
            holder.textViewEstatus.setText("Reprobado");
            holder.textViewEstatus.setTextColor(
                    holder.itemView.getContext().getColor(android.R.color.holo_red_dark));
        }

        // Mostrar fecha
        holder.textViewFecha.setText(calificacion.getFecha());
    }

    @Override
    public int getItemCount() {
        return listaCalificaciones.size();
    }

    public static class CalificacionViewHolder extends RecyclerView.ViewHolder {
        TextView textViewAlumno, textViewMateria, textViewCalificacion,
                textViewFecha, textViewEstatus;

        public CalificacionViewHolder(@NonNull View itemView) {
            super(itemView);
            textViewAlumno = itemView.findViewById(R.id.textViewAlumno);
            textViewMateria = itemView.findViewById(R.id.textViewMateria);
            textViewCalificacion = itemView.findViewById(R.id.textViewCalificacion);
            textViewFecha = itemView.findViewById(R.id.textViewFecha);
            textViewEstatus = itemView.findViewById(R.id.textViewEstatus);
        }
    }
}