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

import java.util.List;

public class TareasActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tareas);

        List<Tarea> datos = DatosEjemplo.getTareas();

        RecyclerView rv = findViewById(R.id.rvTareas);
        rv.setLayoutManager(new LinearLayoutManager(this));

        TareaAdapter adapter = new TareaAdapter(datos, t -> {
            Intent intent = new Intent(TareasActivity.this, DetalleTareaActivity.class);
            intent.putExtra("nombre", t.getNombre());
            intent.putExtra("asignatura", t.getAsignatura());
            intent.putExtra("prioridad", t.getPrioridad());
            intent.putExtra("pomodoros", t.getPomodoros());
            intent.putExtra("fecha", t.getFechaLimite());
            startActivity(intent);
        });
        rv.setAdapter(adapter);
    }
}
