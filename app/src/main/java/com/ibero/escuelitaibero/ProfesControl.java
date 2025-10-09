package com.ibero.escuelitaibero;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import java.util.ArrayList;

public class ProfesControl extends AppCompatActivity {

    private TextInputEditText editTextClave, editTextNombre, editTextCreditos;
    private MaterialButton btnGuardar, btnActualizar, btnEliminar,
            btnLimpiar, btnVerMaterias, btnVolver;
    private ScrollView scrollFormulario;
    private LinearLayout layoutLista;
    private RecyclerView recyclerViewMaterias;
    private TextView textViewTitulo;
    private MateriaAdapter adapter;
    private DataManager dataManager;

    private boolean mostrandoLista = false;
    private Materia materiaSeleccionada = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profes_control);

        // Inicializar DataManager
        dataManager = new DataManager(this);

        // Referenciar elementos
        editTextClave = findViewById(R.id.editTextClave);
        editTextNombre = findViewById(R.id.editTextNombreMateria);
        editTextCreditos = findViewById(R.id.editTextCreditos);

        btnGuardar = findViewById(R.id.btnGuardar);
        btnActualizar = findViewById(R.id.btnActualizar);
        btnEliminar = findViewById(R.id.btnEliminar);
        btnLimpiar = findViewById(R.id.btnLimpiar);
        btnVerMaterias = findViewById(R.id.btnVerMaterias);
        btnVolver = findViewById(R.id.btnVolver);

        scrollFormulario = findViewById(R.id.scrollFormulario);
        layoutLista = findViewById(R.id.layoutLista);
        recyclerViewMaterias = findViewById(R.id.recyclerViewMaterias);
        textViewTitulo = findViewById(R.id.textViewTitulo);

        // Configurar RecyclerView
        recyclerViewMaterias.setLayoutManager(new LinearLayoutManager(this));

        // Inicialmente deshabilitar actualizar y eliminar
        btnActualizar.setEnabled(false);
        btnEliminar.setEnabled(false);

        // Configurar listeners
        configurarListeners();

        // Cargar materias predeterminadas si la tabla está vacía
        cargarMateriasPredeterminadas();
    }

    private void configurarListeners() {
        // Botón Guardar
        btnGuardar.setOnClickListener(v -> guardarMateria());

        // Botón Actualizar
        btnActualizar.setOnClickListener(v -> actualizarMateria());

        // Botón Eliminar
        btnEliminar.setOnClickListener(v -> eliminarMateria());

        // Botón Limpiar
        btnLimpiar.setOnClickListener(v -> limpiarCampos());

        // Botón Ver Materias
        btnVerMaterias.setOnClickListener(v -> {
            if (mostrandoLista) {
                mostrarFormulario();
            } else {
                mostrarLista();
            }
        });

        // Botón Volver
        btnVolver.setOnClickListener(v -> {
            if (mostrandoLista) {
                mostrarFormulario();
            } else {
                finish();
            }
        });
    }

    private void guardarMateria() {
        String clave = editTextClave.getText().toString().trim().toUpperCase();
        String nombre = editTextNombre.getText().toString().trim();
        String creditosStr = editTextCreditos.getText().toString().trim();

        if (clave.isEmpty() || nombre.isEmpty() || creditosStr.isEmpty()) {
            Toast.makeText(this, "Complete todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        if (clave.length() > 5) {
            Toast.makeText(this, "La clave debe tener máximo 5 caracteres",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int creditos = Integer.parseInt(creditosStr);
            Materia nuevaMateria = new Materia(clave, nombre, creditos);
            long resultado = dataManager.guardarMateria(nuevaMateria);

            if (resultado != -1) {
                Toast.makeText(this, "Materia guardada: " + clave,
                        Toast.LENGTH_LONG).show();
                limpiarCampos();
            } else {
                Toast.makeText(this, "Error: La clave ya existe",
                        Toast.LENGTH_SHORT).show();
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Los créditos deben ser un número",
                    Toast.LENGTH_SHORT).show();
        }
    }

    private void actualizarMateria() {
        if (materiaSeleccionada == null) return;

        String nombre = editTextNombre.getText().toString().trim();
        String creditosStr = editTextCreditos.getText().toString().trim();

        if (nombre.isEmpty() || creditosStr.isEmpty()) {
            Toast.makeText(this, "Complete todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int creditos = Integer.parseInt(creditosStr);

            // Actualizamos los datos de la materia seleccionada
            materiaSeleccionada.setNombre(nombre);
            materiaSeleccionada.setCreditos(creditos);

            int resultado = dataManager.actualizarMateria(materiaSeleccionada);

            if (resultado > 0) {
                Toast.makeText(this, "Materia actualizada", Toast.LENGTH_SHORT).show();
                limpiarCampos();
            } else {
                Toast.makeText(this, "Error al actualizar", Toast.LENGTH_SHORT).show();
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Los créditos deben ser un número",
                    Toast.LENGTH_SHORT).show();
        }
    }

    private void eliminarMateria() {
        if (materiaSeleccionada == null) return;

        int resultado = dataManager.eliminarMateria(materiaSeleccionada.getClave());

        if (resultado > 0) {
            Toast.makeText(this, "Materia eliminada", Toast.LENGTH_SHORT).show();
            limpiarCampos();
        } else {
            Toast.makeText(this, "Error al eliminar", Toast.LENGTH_SHORT).show();
        }
    }

    private void mostrarLista() {
        ArrayList<Materia> listaMaterias = dataManager.leerMaterias();

        if (listaMaterias.isEmpty()) {
            Toast.makeText(this, "No hay materias registradas", Toast.LENGTH_SHORT).show();
        } else {
            adapter = new MateriaAdapter(listaMaterias, materia -> {
                // Cuando se selecciona una materia
                cargarMateriaEnFormulario(materia);
                mostrarFormulario();
            });
            recyclerViewMaterias.setAdapter(adapter);

            scrollFormulario.setVisibility(View.GONE);
            layoutLista.setVisibility(View.VISIBLE);
            textViewTitulo.setText("Lista de Materias");
            btnVerMaterias.setText("Volver al Formulario");
            mostrandoLista = true;

            Toast.makeText(this, "Total: " + listaMaterias.size() + " materias",
                    Toast.LENGTH_SHORT).show();
        }
    }

    private void mostrarFormulario() {
        scrollFormulario.setVisibility(View.VISIBLE);
        layoutLista.setVisibility(View.GONE);
        textViewTitulo.setText("Registro de Materias");
        btnVerMaterias.setText("Ver Materias");
        mostrandoLista = false;
    }

    private void cargarMateriaEnFormulario(Materia materia) {
        materiaSeleccionada = materia;
        editTextClave.setText(materia.getClave());
        editTextClave.setEnabled(false); // No se puede cambiar la clave
        editTextNombre.setText(materia.getNombre());
        editTextCreditos.setText(String.valueOf(materia.getCreditos()));

        // Habilitar botones de actualizar y eliminar
        btnGuardar.setEnabled(false);
        btnActualizar.setEnabled(true);
        btnEliminar.setEnabled(true);
    }

    private void limpiarCampos() {
        materiaSeleccionada = null;
        editTextClave.setText("");
        editTextClave.setEnabled(true);
        editTextNombre.setText("");
        editTextCreditos.setText("");

        // Restaurar estado de botones
        btnGuardar.setEnabled(true);
        btnActualizar.setEnabled(false);
        btnEliminar.setEnabled(false);
    }

    private void cargarMateriasPredeterminadas() {
        ArrayList<Materia> materias = dataManager.leerMaterias();
        if (materias.isEmpty()) {
            // Cargar las materias del ejemplo
            dataManager.guardarMateria(new Materia("ESP-1", "Literatura Universal", 10));
            dataManager.guardarMateria(new Materia("FIS-1", "Mecánica Clásica", 10));
            dataManager.guardarMateria(new Materia("HIS-1", "Historia de México Contemporáneo", 10));
            dataManager.guardarMateria(new Materia("MAT-1", "Álgebra Lineal", 10));
            dataManager.guardarMateria(new Materia("PRO-1", "Fundamentos de Programación", 10));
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