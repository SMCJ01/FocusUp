package com.udh.focusup.controller;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.udh.focusup.R;
import com.udh.focusup.data.TareaRepositorio;
import com.udh.focusup.model.Tarea;
import com.udh.focusup.view.TareaAdapter;

import java.util.List;

public class TareasActivity extends AppCompatActivity {

    private RecyclerView rv;
    private ProgressBar pbCargando;
    private TextView tvVacio;
    private TareaAdapter adapter;
    private TareaRepositorio repositorio;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tareas);

        repositorio = new TareaRepositorio(this);

        rv = findViewById(R.id.rvTareas);
        pbCargando = findViewById(R.id.pbCargando);
        tvVacio = findViewById(R.id.tvVacio);

        rv.setLayoutManager(new LinearLayoutManager(this));

        adapter = new TareaAdapter(t -> {
            Intent intent = new Intent(TareasActivity.this, DetalleTareaActivity.class);
            intent.putExtra("id", t.getId());
            intent.putExtra("nombre", t.getNombre());
            intent.putExtra("asignatura", t.getAsignatura());
            intent.putExtra("prioridad", t.getPrioridad());
            intent.putExtra("pomodoros", t.getPomodoros());
            intent.putExtra("fecha", t.getFechaLimite());
            startActivity(intent);
        });
        rv.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargar();
    }

    private void cargar() {
        pbCargando.setVisibility(View.VISIBLE);
        tvVacio.setVisibility(View.GONE);

        repositorio.listar(new TareaRepositorio.Callback<List<Tarea>>() {
            @Override
            public void onExito(List<Tarea> tareas) {
                pbCargando.setVisibility(View.GONE);
                adapter.actualizar(tareas);
                tvVacio.setText(R.string.msg_sin_tareas);
                tvVacio.setVisibility(tareas.isEmpty() ? View.VISIBLE : View.GONE);
            }

            @Override
            public void onError(String mensaje) {
                pbCargando.setVisibility(View.GONE);
                tvVacio.setText(mensaje);
                tvVacio.setVisibility(View.VISIBLE);
            }
        });
    }
}
