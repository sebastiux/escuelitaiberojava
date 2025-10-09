package com.ibero.escuelitaibero;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textfield.TextInputEditText;
import java.util.ArrayList;

public class AlumnosView extends AppCompatActivity {

    private TextInputEditText editTextMatricula;
    private MaterialButton btnBuscar, btnLimpiar, btnVolver;
    private MaterialCardView cardInfoAlumno;
    private TextView textViewNombreAlumno, textViewPromedioGeneral;
    private RecyclerView recyclerViewCalificaciones;
    private LinearLayout containerCalificaciones; // Agregado

    private DataManager dataManager;
    private CalificacionAlumnoAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_alumnos_view);

        dataManager = new DataManager(this);
        inicializarVistas();

        // Configurar RecyclerView
        recyclerViewCalificaciones.setLayoutManager(new LinearLayoutManager(this));
        recyclerViewCalificaciones.setHasFixedSize(false);
        recyclerViewCalificaciones.setNestedScrollingEnabled(false);

        configurarListeners();
    }

    private void inicializarVistas() {
        editTextMatricula = findViewById(R.id.editTextMatricula);
        btnBuscar = findViewById(R.id.btnBuscar);
        btnLimpiar = findViewById(R.id.btnLimpiar);
        btnVolver = findViewById(R.id.btnVolver);

        cardInfoAlumno = findViewById(R.id.cardInfoAlumno);
        textViewNombreAlumno = findViewById(R.id.textViewNombreAlumno);
        textViewPromedioGeneral = findViewById(R.id.textViewPromedioGeneral);
        recyclerViewCalificaciones = findViewById(R.id.recyclerViewCalificaciones);
        containerCalificaciones = findViewById(R.id.containerCalificaciones); // Agregado
    }

    private void configurarListeners() {
        btnBuscar.setOnClickListener(v -> buscarCalificaciones());
        btnLimpiar.setOnClickListener(v -> limpiarBusqueda());
        btnVolver.setOnClickListener(v -> finish());

        // Permitir búsqueda con Enter
        editTextMatricula.setOnEditorActionListener((v, actionId, event) -> {
            buscarCalificaciones();
            return true;
        });
    }

    private void buscarCalificaciones() {
        String matriculaStr = editTextMatricula.getText().toString().trim();

        if (matriculaStr.isEmpty()) {
            Toast.makeText(this, "Por favor ingresa tu matrícula", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int matricula = Integer.parseInt(matriculaStr);

            // Buscar alumno
            Alumno alumno = buscarAlumnoPorMatricula(matricula);

            if (alumno == null) {
                Toast.makeText(this, "No se encontró alumno con matrícula: " + matricula,
                        Toast.LENGTH_LONG).show();
                limpiarBusqueda();
                return;
            }

            // Mostrar nombre del alumno
            String nombreCompleto = alumno.getNombre() + " " + alumno.getApellidoPaterno();
            if (alumno.getApellidoMaterno() != null && !alumno.getApellidoMaterno().isEmpty()) {
                nombreCompleto += " " + alumno.getApellidoMaterno();
            }
            textViewNombreAlumno.setText(nombreCompleto);

            // Obtener calificaciones
            ArrayList<Calificacion> calificaciones =
                    dataManager.leerCalificacionesPorAlumno(matricula);

            if (calificaciones.isEmpty()) {
                Toast.makeText(this, "No tienes calificaciones registradas",
                        Toast.LENGTH_LONG).show();
                cardInfoAlumno.setVisibility(View.VISIBLE);
                textViewPromedioGeneral.setText("Promedio: Sin calificaciones");
                textViewPromedioGeneral.setTextColor(getColor(android.R.color.darker_gray));
                containerCalificaciones.setVisibility(View.GONE); // Ocultar contenedor
            } else {
                mostrarCalificaciones(calificaciones);
            }

        } catch (NumberFormatException e) {
            Toast.makeText(this, "La matrícula debe ser un número válido",
                    Toast.LENGTH_SHORT).show();
            limpiarBusqueda();
        }
    }

    private Alumno buscarAlumnoPorMatricula(int matricula) {
        ArrayList<Alumno> alumnos = dataManager.leerAlumnos();
        for (Alumno alumno : alumnos) {
            if (alumno.getMatricula() == matricula) {
                return alumno;
            }
        }
        return null;
    }

    private void mostrarCalificaciones(ArrayList<Calificacion> calificaciones) {
        // Calcular promedio
        float suma = 0;
        int contador = 0;
        for (Calificacion cal : calificaciones) {
            suma += cal.getCalificacion();
            contador++;
        }
        float promedio = contador > 0 ? suma / contador : 0;

        textViewPromedioGeneral.setText(String.format("Promedio: %.2f", promedio));

        // Color según promedio
        if (promedio >= 9.0) {
            textViewPromedioGeneral.setTextColor(getColor(android.R.color.holo_green_dark));
        } else if (promedio >= 8.0) {
            textViewPromedioGeneral.setTextColor(getColor(android.R.color.holo_blue_dark));
        } else if (promedio >= 6.0) {
            textViewPromedioGeneral.setTextColor(getColor(android.R.color.holo_orange_dark));
        } else {
            textViewPromedioGeneral.setTextColor(getColor(android.R.color.holo_red_dark));
        }

        // Mostrar tarjetas de calificaciones
        adapter = new CalificacionAlumnoAdapter(calificaciones, dataManager);
        recyclerViewCalificaciones.setAdapter(adapter);

        // Hacer visibles los elementos
        cardInfoAlumno.setVisibility(View.VISIBLE);
        containerCalificaciones.setVisibility(View.VISIBLE); // Mostrar contenedor

        // Mensaje de confirmación
        Toast.makeText(this,
                "Mostrando " + calificaciones.size() + " calificaciones",
                Toast.LENGTH_SHORT).show();
    }

    private void limpiarBusqueda() {
        editTextMatricula.setText("");
        cardInfoAlumno.setVisibility(View.GONE);
        containerCalificaciones.setVisibility(View.GONE); // Ocultar contenedor

        // Limpiar el adapter si existe
        if (recyclerViewCalificaciones != null) {
            recyclerViewCalificaciones.setAdapter(null);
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