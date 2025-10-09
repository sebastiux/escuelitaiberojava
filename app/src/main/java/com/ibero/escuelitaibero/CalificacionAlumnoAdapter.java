package com.ibero.escuelitaibero;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;

public class CalificacionAlumnoAdapter extends
        RecyclerView.Adapter<CalificacionAlumnoAdapter.ViewHolder> {

    private ArrayList<Calificacion> calificaciones;
    private HashMap<String, String> nombresMaterias;

    public CalificacionAlumnoAdapter(ArrayList<Calificacion> calificaciones,
                                     DataManager dataManager) {
        this.calificaciones = calificaciones;
        cargarNombresMaterias(dataManager);
    }

    private void cargarNombresMaterias(DataManager dataManager) {
        nombresMaterias = new HashMap<>();
        ArrayList<Materia> materias = dataManager.leerMaterias();
        for (Materia materia : materias) {
            nombresMaterias.put(materia.getClave(), materia.getNombre());
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_calificacion_alumno, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Calificacion cal = calificaciones.get(position);

        // Mostrar clave y nombre de materia
        holder.textViewClave.setText(cal.getMateria());
        String nombreMateria = nombresMaterias.get(cal.getMateria());
        holder.textViewNombreMateria.setText(nombreMateria != null ?
                nombreMateria : "Materia desconocida");

        // Mostrar calificación con formato
        holder.textViewCalificacion.setText(String.format("%.2f", cal.getCalificacion()));

        // Color según calificación
        float nota = cal.getCalificacion();
        if (nota >= 9.0) {
            holder.textViewCalificacion.setTextColor(
                    holder.itemView.getContext().getColor(android.R.color.holo_green_dark));
        } else if (nota >= 6.0) {
            holder.textViewCalificacion.setTextColor(
                    holder.itemView.getContext().getColor(android.R.color.holo_blue_dark));
        } else {
            holder.textViewCalificacion.setTextColor(
                    holder.itemView.getContext().getColor(android.R.color.holo_red_dark));
        }
    }

    @Override
    public int getItemCount() {
        return calificaciones.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView textViewClave, textViewNombreMateria, textViewCalificacion;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            textViewClave = itemView.findViewById(R.id.textViewClave);
            textViewNombreMateria = itemView.findViewById(R.id.textViewNombreMateria);
            textViewCalificacion = itemView.findViewById(R.id.textViewCalificacion);
        }
    }
}