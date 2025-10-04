package com.ibero.escuelitaibero;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.card.MaterialCardView;

public class MainActivity extends AppCompatActivity {

    private MaterialCardView cardButton1, cardButton2, cardButton3; //Botones en forma de tarjeta

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Referenciar los cards
        cardButton1 = findViewById(R.id.cardButton1);
        cardButton2 = findViewById(R.id.cardButton2);
        cardButton3 = findViewById(R.id.cardButton3);

        // Configurar listeners
        cardButton1.setOnClickListener(v -> {
            //Toast.makeText(this, "Control Escolar", Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(MainActivity.this, ControlEscolar.class);
            startActivity(intent);
        });

        cardButton2.setOnClickListener(v -> {
            //Toast.makeText(this, "Alumnos", Toast.LENGTH_SHORT).show();

             Intent intent = new Intent(MainActivity.this, AlumnosView.class);
            startActivity(intent);
        });

        cardButton3.setOnClickListener(v -> {
            //Toast.makeText(this, "Profesores", Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(MainActivity.this, ProfeView.class);
            startActivity(intent);
        });
    }
}