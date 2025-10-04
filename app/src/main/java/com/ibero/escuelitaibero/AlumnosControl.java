package com.ibero.escuelitaibero;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import java.util.ArrayList;

public class AlumnosControl extends AppCompatActivity {

    private TextInputEditText editTextNombre, editTextApellidoPaterno,
            editTextApellidoMaterno, editTextFecha;
    private RadioGroup radioGroupSexo;
    private MaterialButton btnGuardar, btnVerRegistro, btnVolver;
    private ScrollView scrollFormulario;
    private LinearLayout layoutLista;
    private RecyclerView recyclerViewAlumnos;
    private TextView textViewTitulo;
    private AlumnoAdapter adapter;
    private DataManager dataManager;

    private boolean mostrandoLista = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_alumnos_control);

        // Inicializar DataManager
        dataManager = new DataManager(this);

        // Referenciar elementos
        editTextNombre = findViewById(R.id.editTextNombre);
        editTextApellidoPaterno = findViewById(R.id.editTextApellidoPaterno);
        editTextApellidoMaterno = findViewById(R.id.editTextApellidoMaterno);
        editTextFecha = findViewById(R.id.editTextFecha);
        radioGroupSexo = findViewById(R.id.radioGroupSexo);

        btnGuardar = findViewById(R.id.btnGuardar);
        btnVerRegistro = findViewById(R.id.btnVerRegistro);
        btnVolver = findViewById(R.id.btnVolver);

        scrollFormulario = findViewById(R.id.scrollFormulario);
        layoutLista = findViewById(R.id.layoutLista);
        recyclerViewAlumnos = findViewById(R.id.recyclerViewAlumnos);
        textViewTitulo = findViewById(R.id.textViewTitulo);

        // Configurar RecyclerView
        recyclerViewAlumnos.setLayoutManager(new LinearLayoutManager(this));

        // Botón Guardar
        btnGuardar.setOnClickListener(v -> guardarAlumno());

        // Botón Ver Registro
        btnVerRegistro.setOnClickListener(v -> mostrarLista());

        // Botón Volver
        btnVolver.setOnClickListener(v -> {
            if (mostrandoLista) {
                mostrarFormulario();
            } else {
                finish();
            }
        });
    }

    private void guardarAlumno() {
        String nombre = editTextNombre.getText().toString().trim();
        String apellidoP = editTextApellidoPaterno.getText().toString().trim();
        String apellidoM = editTextApellidoMaterno.getText().toString().trim();
        String fecha = editTextFecha.getText().toString().trim();

        int selectedId = radioGroupSexo.getCheckedRadioButtonId();
        String sexo = "";
        if (selectedId == R.id.radioMasculino) {
            sexo = "M";
        } else if (selectedId == R.id.radioFemenino) {
            sexo = "F";
        }

        if (nombre.isEmpty() || apellidoP.isEmpty() || fecha.isEmpty() || sexo.isEmpty()) {
            Toast.makeText(this, "Complete los campos obligatorios",
                    Toast.LENGTH_SHORT).show();
        } else {
            Alumno nuevoAlumno = new Alumno(nombre, apellidoP, apellidoM, fecha, sexo);
            long resultado = dataManager.guardarAlumno(nuevoAlumno);

            if (resultado != -1) {
                Toast.makeText(this, "Alumno guardado - Matrícula: " + resultado,
                        Toast.LENGTH_LONG).show();
                limpiarCampos();
            } else {
                Toast.makeText(this, "Error al guardar", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void mostrarLista() {
        ArrayList<Alumno> listaAlumnos = dataManager.leerAlumnos();

        if (listaAlumnos.isEmpty()) {
            Toast.makeText(this, "No hay alumnos registrados", Toast.LENGTH_SHORT).show();
        } else {
            adapter = new AlumnoAdapter(listaAlumnos);
            recyclerViewAlumnos.setAdapter(adapter);

            scrollFormulario.setVisibility(View.GONE);
            layoutLista.setVisibility(View.VISIBLE);
            textViewTitulo.setText("Lista de Alumnos");
            mostrandoLista = true;

            Toast.makeText(this, "Total: " + listaAlumnos.size() + " alumnos",
                    Toast.LENGTH_SHORT).show();
        }
    }

    private void mostrarFormulario() {
        scrollFormulario.setVisibility(View.VISIBLE);
        layoutLista.setVisibility(View.GONE);
        textViewTitulo.setText("Registro de Alumnos");
        mostrandoLista = false;
    }

    private void limpiarCampos() {
        editTextNombre.setText("");
        editTextApellidoPaterno.setText("");
        editTextApellidoMaterno.setText("");
        editTextFecha.setText("");
        radioGroupSexo.clearCheck();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (dataManager != null) {
            dataManager.cerrar();
        }
    }
}