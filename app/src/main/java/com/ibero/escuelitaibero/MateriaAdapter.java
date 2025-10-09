package com.ibero.escuelitaibero;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class MateriaAdapter extends RecyclerView.Adapter<MateriaAdapter.MateriaViewHolder> {

    private ArrayList<Materia> listaMaterias;
    private OnMateriaClickListener listener;

    public interface OnMateriaClickListener {
        void onMateriaClick(Materia materia);
    }

    public MateriaAdapter(ArrayList<Materia> listaMaterias, OnMateriaClickListener listener) {
        this.listaMaterias = listaMaterias;
        this.listener = listener;
    }

    @NonNull
    @Override
    public MateriaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_materia, parent, false);
        return new MateriaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MateriaViewHolder holder, int position) {
        Materia materia = listaMaterias.get(position);

        holder.textViewClave.setText(materia.getClave());
        holder.textViewNombre.setText(materia.getNombre());
        holder.textViewCreditos.setText(materia.getCreditos() + " créditos");

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onMateriaClick(materia);
            }
        });
    }

    @Override
    public int getItemCount() {
        return listaMaterias.size();
    }

    public static class MateriaViewHolder extends RecyclerView.ViewHolder {
        TextView textViewClave, textViewNombre, textViewCreditos;

        public MateriaViewHolder(@NonNull View itemView) {
            super(itemView);
            textViewClave = itemView.findViewById(R.id.textViewClave);
            textViewNombre = itemView.findViewById(R.id.textViewNombre);
            textViewCreditos = itemView.findViewById(R.id.textViewCreditos);
        }
    }
}