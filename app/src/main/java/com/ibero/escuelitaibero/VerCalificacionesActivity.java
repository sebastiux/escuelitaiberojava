package com.ibero.escuelitaibero;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;

public class VerCalificacionesActivity extends AppCompatActivity {

    private RecyclerView recyclerViewCalificaciones;
    private MaterialButton btnVolver;
    private DataManager dataManager;
    private CalificacionAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ver_calificaciones);

        dataManager = new DataManager(this);

        recyclerViewCalificaciones = findViewById(R.id.recyclerViewCalificaciones);
        btnVolver = findViewById(R.id.btnVolver);

        recyclerViewCalificaciones.setLayoutManager(new LinearLayoutManager(this));

        cargarCalificaciones();

        btnVolver.setOnClickListener(v -> finish());
    }

    private void cargarCalificaciones() {
        ArrayList<Calificacion> listaCalificaciones = dataManager.leerCalificaciones();

        if (listaCalificaciones.isEmpty()) {
            Toast.makeText(this, "No hay calificaciones registradas",
                    Toast.LENGTH_SHORT).show();
        } else {
            // Aquí podrías mejorar mostrando los nombres en lugar de IDs
            adapter = new CalificacionAdapter(listaCalificaciones, dataManager);
            recyclerViewCalificaciones.setAdapter(adapter);

            Toast.makeText(this, "Total: " + listaCalificaciones.size() + " calificaciones",
                    Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (dataManager != null) {
            dataManager.cerrar();
        }
    }
}