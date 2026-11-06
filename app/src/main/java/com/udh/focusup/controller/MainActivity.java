package com.udh.focusup.controller;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.udh.focusup.R;

public class MainActivity extends AppCompatActivity {

    TextView tvBienvenida;
    Button btnMisTareas, btnNuevaTarea;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        tvBienvenida = findViewById(R.id.tvBienvenida);
        btnMisTareas = findViewById(R.id.btnMisTareas);
        btnNuevaTarea = findViewById(R.id.btnNuevaTarea);

        // recibimos el nombre que viene del login
        String nombre = getIntent().getStringExtra("nombre");
        tvBienvenida.setText(getString(R.string.bienvenido) + " " + nombre);

        btnMisTareas.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, TareasActivity.class);
                startActivity(intent);
            }
        });

        btnNuevaTarea.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, NuevaTareaActivity.class);
                startActivity(intent);
            }
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu_principal, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.menuTareas) {
            Intent intent = new Intent(MainActivity.this, TareasActivity.class);
            startActivity(intent);
        } else if (item.getItemId() == R.id.menuNuevaTarea) {
            Intent intent = new Intent(MainActivity.this, NuevaTareaActivity.class);
            startActivity(intent);
        } else if (item.getItemId() == R.id.menuCerrarSesion) {
            Intent intent = new Intent(MainActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        }
        return super.onOptionsItemSelected(item);
    }
}
