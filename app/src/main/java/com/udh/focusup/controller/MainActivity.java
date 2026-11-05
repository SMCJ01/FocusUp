package com.udh.focusup.controller;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.udh.focusup.R;

public class MainActivity extends AppCompatActivity {

    TextView tvBienvenida;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvBienvenida = findViewById(R.id.tvBienvenida);

        // recibimos el nombre que viene del login
        String nombre = getIntent().getStringExtra("nombre");
        if (nombre != null) {
            tvBienvenida.setText(getString(R.string.saludo, nombre));
        }
    }
}
