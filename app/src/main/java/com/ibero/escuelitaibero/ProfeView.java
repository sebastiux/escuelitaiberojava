package com.ibero.escuelitaibero;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class ProfeView extends AppCompatActivity {

    private Spinner spinnerAlumnos, spinnerMaterias;
    private TextInputEditText editTextCalificacion, editTextFecha;
    private MaterialButton btnGuardarCalificacion, btnVerCalificaciones,
            btnLimpiar, btnVolver;
    private DataManager dataManager;

    private ArrayList<Alumno> listaAlumnos;
    private ArrayList<Materia> listaMaterias;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profe_view);

        // Inicializar DataManager
        dataManager = new DataManager(this);

        // Referenciar elementos
        spinnerAlumnos = findViewById(R.id.spinnerAlumnos);
        spinnerMaterias = findViewById(R.id.spinnerMaterias);
        editTextCalificacion = findViewById(R.id.editTextCalificacion);
        editTextFecha = findViewById(R.id.editTextFecha);

        btnGuardarCalificacion = findViewById(R.id.btnGuardarCalificacion);
        btnVerCalificaciones = findViewById(R.id.btnVerCalificaciones);
        btnLimpiar = findViewById(R.id.btnLimpiar);
        btnVolver = findViewById(R.id.btnVolver);

        // Cargar datos en los spinners
        cargarDatos();

        // Poner fecha actual por defecto
        setFechaActual();

        // Configurar listeners
        configurarListeners();
    }

    private void cargarDatos() {
        // Cargar alumnos
        listaAlumnos = dataManager.leerAlumnos();
        if (listaAlumnos.isEmpty()) {
            Toast.makeText(this, "No hay alumnos registrados", Toast.LENGTH_SHORT).show();
            // Agregar un elemento vacío para evitar errores
            listaAlumnos.add(new Alumno("Sin alumnos", "", "", "", ""));
        }

        ArrayAdapter<Alumno> adapterAlumnos = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, listaAlumnos);
        adapterAlumnos.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerAlumnos.setAdapter(adapterAlumnos);

        // Cargar materias
        listaMaterias = dataManager.leerMaterias();
        if (listaMaterias.isEmpty()) {
            Toast.makeText(this, "No hay materias registradas", Toast.LENGTH_SHORT).show();
            // Agregar un elemento vacío para evitar errores
            listaMaterias.add(new Materia("XXX", "Sin materias", 0));
        }

        ArrayAdapter<Materia> adapterMaterias = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, listaMaterias);
        adapterMaterias.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerMaterias.setAdapter(adapterMaterias);
    }

    private void setFechaActual() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        String fechaActual = sdf.format(new Date());
        editTextFecha.setText(fechaActual);
    }

    private void configurarListeners() {
        // Botón Guardar Calificación
        btnGuardarCalificacion.setOnClickListener(v -> guardarCalificacion());

        // Botón Ver Calificaciones
        btnVerCalificaciones.setOnClickListener(v -> {
            Intent intent = new Intent(ProfeView.this, VerCalificacionesActivity.class);
            startActivity(intent);
        });

        // Botón Limpiar
        btnLimpiar.setOnClickListener(v -> limpiarCampos());

        // Botón Volver
        btnVolver.setOnClickListener(v -> finish());
    }

    private void guardarCalificacion() {
        // Verificar que hay alumnos y materias válidos
        if (listaAlumnos.isEmpty() || listaAlumnos.get(0).getNombre().equals("Sin alumnos")) {
            Toast.makeText(this, "Primero registre alumnos", Toast.LENGTH_SHORT).show();
            return;
        }

        if (listaMaterias.isEmpty() || listaMaterias.get(0).getNombre().equals("Sin materias")) {
            Toast.makeText(this, "Primero registre materias", Toast.LENGTH_SHORT).show();
            return;
        }

        // Obtener datos seleccionados
        Alumno alumnoSeleccionado = (Alumno) spinnerAlumnos.getSelectedItem();
        Materia materiaSeleccionada = (Materia) spinnerMaterias.getSelectedItem();
        String calificacionStr = editTextCalificacion.getText().toString().trim();
        String fecha = editTextFecha.getText().toString().trim();

        // Validaciones
        if (calificacionStr.isEmpty() || fecha.isEmpty()) {
            Toast.makeText(this, "Complete todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            float calificacion = Float.parseFloat(calificacionStr);

            // Validar rango de calificación
            if (calificacion < 0 || calificacion > 10) {
                Toast.makeText(this, "La calificación debe estar entre 0 y 10",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            // Crear objeto Calificacion
            Calificacion nuevaCalificacion = new Calificacion(
                    alumnoSeleccionado.getMatricula(),
                    materiaSeleccionada.getClave(),
                    calificacion,
                    fecha
            );

            // Guardar en base de datos
            long resultado = dataManager.guardarCalificacion(nuevaCalificacion);

            if (resultado != -1) {
                Toast.makeText(this,
                        "Calificación guardada:\n" +
                                alumnoSeleccionado.getNombre() + " - " +
                                materiaSeleccionada.getNombre() + ": " + calificacion,
                        Toast.LENGTH_LONG).show();
                limpiarCampos();
            } else {
                Toast.makeText(this,
                        "Error: Ya existe una calificación para este alumno en esta materia",
                        Toast.LENGTH_LONG).show();
            }

        } catch (NumberFormatException e) {
            Toast.makeText(this, "La calificación debe ser un número válido",
                    Toast.LENGTH_SHORT).show();
        }
    }

    private void limpiarCampos() {
        spinnerAlumnos.setSelection(0);
        spinnerMaterias.setSelection(0);
        editTextCalificacion.setText("");
        setFechaActual();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Recargar datos por si se agregaron nuevos alumnos o materias
        cargarDatos();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (dataManager != null) {
            dataManager.cerrar();
        }
    }
}