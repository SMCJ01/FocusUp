package com.udh.focusup.controller;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.udh.focusup.R;
import com.udh.focusup.model.DatosEjemplo;
import com.udh.focusup.model.Tarea;
import com.udh.focusup.view.TareaAdapter;

import java.util.ArrayList;

public class TareasActivity extends AppCompatActivity {

    RecyclerView rvTareas;
    TareaAdapter adapter;
    ArrayList<Tarea> listaTareas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tareas);
        setTitle(R.string.titulo_tareas);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        rvTareas = findViewById(R.id.rvTareas);

        // datos de ejemplo que vienen del model
        listaTareas = DatosEjemplo.getTareas();

        adapter = new TareaAdapter(listaTareas, tarea ->
                Toast.makeText(this, tarea.getNombre(), Toast.LENGTH_SHORT).show());

        rvTareas.setLayoutManager(new LinearLayoutManager(this));
        rvTareas.setAdapter(adapter);
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
