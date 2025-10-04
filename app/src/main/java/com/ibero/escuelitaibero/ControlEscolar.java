package com.ibero.escuelitaibero;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

public class ControlEscolar extends AppCompatActivity {

    private MaterialCardView cardButtonAlumnos, cardButtonProfesores;
    private MaterialButton btnVolver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_control_escolar);

        // Referenciar elementos
        cardButtonAlumnos = findViewById(R.id.cardButtonAlumnos);
        cardButtonProfesores = findViewById(R.id.cardButtonProfesores);
        btnVolver = findViewById(R.id.btnVolver);

        // Click en Alumnos
        cardButtonAlumnos.setOnClickListener(v -> {
            //Toast.makeText(this, "Módulo de Alumnos", Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(ControlEscolar.this, AlumnosControl.class);
            startActivity(intent);
        });

        // Click en Profesores
        cardButtonProfesores.setOnClickListener(v -> {
            //Toast.makeText(this, "Módulo de Profesores", Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(ControlEscolar.this, ProfesControl.class);
            startActivity(intent);
        });

        // Botón volver
        btnVolver.setOnClickListener(v -> {
            finish(); // Cierra esta activity y regresa a MainActivity
        });
    }
}