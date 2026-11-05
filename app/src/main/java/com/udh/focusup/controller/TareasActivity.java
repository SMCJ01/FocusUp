package com.udh.focusup.controller;

import android.content.Intent;
import android.os.Bundle;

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

        // al tocar una tarea abrimos el detalle y le mandamos los datos
        adapter = new TareaAdapter(listaTareas, tarea -> {
            Intent intent = new Intent(TareasActivity.this, DetalleTareaActivity.class);
            intent.putExtra("nombre", tarea.getNombre());
            intent.putExtra("asignatura", tarea.getAsignatura());
            intent.putExtra("prioridad", tarea.getPrioridad());
            intent.putExtra("pomodoros", tarea.getPomodoros());
            intent.putExtra("fecha", tarea.getFechaLimite());
            intent.putExtra("descripcion", tarea.getDescripcion());
            startActivity(intent);
        });

        rvTareas.setLayoutManager(new LinearLayoutManager(this));
        rvTareas.setAdapter(adapter);
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
