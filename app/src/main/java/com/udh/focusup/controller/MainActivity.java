package com.udh.focusup.controller;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.udh.focusup.R;

public class MainActivity extends AppCompatActivity {

    TextView tvBienvenida;
    Button btnMisTareas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvBienvenida = findViewById(R.id.tvBienvenida);
        btnMisTareas = findViewById(R.id.btnMisTareas);

        // recibimos el nombre que viene del login
        String nombre = getIntent().getStringExtra("nombre");
        if (nombre != null) {
            tvBienvenida.setText(getString(R.string.saludo, nombre));
        }

        btnMisTareas.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, TareasActivity.class);
            startActivity(intent);
        });
    }
}
