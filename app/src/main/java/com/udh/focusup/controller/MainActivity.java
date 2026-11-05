package com.udh.focusup.controller;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.udh.focusup.R;

public class MainActivity extends AppCompatActivity {

    TextView tvBienvenida;
    Button btnMisTareas, btnNuevaTarea;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvBienvenida = findViewById(R.id.tvBienvenida);
        btnMisTareas = findViewById(R.id.btnMisTareas);
        btnNuevaTarea = findViewById(R.id.btnNuevaTarea);

        // recibimos el nombre que viene del login
        String nombre = getIntent().getStringExtra("nombre");
        if (nombre != null) {
            tvBienvenida.setText(getString(R.string.saludo, nombre));
        }

        btnMisTareas.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, TareasActivity.class);
            startActivity(intent);
        });

        btnNuevaTarea.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, NuevaTareaActivity.class);
            startActivity(intent);
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_principal, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.menuTareas) {
            startActivity(new Intent(this, TareasActivity.class));
            return true;
        } else if (id == R.id.menuNuevaTarea) {
            startActivity(new Intent(this, NuevaTareaActivity.class));
            return true;
        } else if (id == R.id.menuCerrarSesion) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
