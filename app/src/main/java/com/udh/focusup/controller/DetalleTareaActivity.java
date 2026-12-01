package com.udh.focusup.controller;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.udh.focusup.R;
import com.udh.focusup.data.TareaRepositorio;
import com.udh.focusup.model.Tarea;

public class DetalleTareaActivity extends AppCompatActivity {

    TextView tvNombre, tvAsignatura, tvPrioridad, tvPomodoros, tvFecha, tvEstado;
    Button btnVolver, btnEditar, btnEliminar, btnCompletar, btnPomodoro;

    private TareaRepositorio repositorio;
    private Tarea tarea;
    private int idTarea;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_tarea);

        repositorio = new TareaRepositorio(this);
        idTarea = getIntent().getIntExtra("id", 0);

        tvNombre = findViewById(R.id.tvNombre);
        tvAsignatura = findViewById(R.id.tvAsignatura);
        tvPrioridad = findViewById(R.id.tvPrioridad);
        tvPomodoros = findViewById(R.id.tvPomodoros);
        tvFecha = findViewById(R.id.tvFecha);
        tvEstado = findViewById(R.id.tvEstado);
        btnCompletar = findViewById(R.id.btnCompletar);
        btnPomodoro = findViewById(R.id.btnPomodoro);
        btnVolver = findViewById(R.id.btnVolver);
        btnEditar = findViewById(R.id.btnEditar);
        btnEliminar = findViewById(R.id.btnEliminar);

        btnVolver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        btnEditar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(DetalleTareaActivity.this, NuevaTareaActivity.class);
                intent.putExtra("id", idTarea);
                startActivity(intent);
            }
        });

        btnPomodoro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(DetalleTareaActivity.this, TemporizadorActivity.class);
                intent.putExtra("id", idTarea);
                startActivity(intent);
            }
        });

        btnCompletar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                cambiarEstado();
            }
        });

        btnEliminar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                confirmarEliminar();
            }
        });
    }

    private void confirmarEliminar() {
        if (tarea == null) return;
        new AlertDialog.Builder(this)
                .setTitle(R.string.titulo_eliminar)
                .setMessage(R.string.msg_confirmar_eliminar)
                .setPositiveButton(R.string.btn_eliminar, (dialogo, which) -> eliminar())
                .setNegativeButton(R.string.btn_cancelar, null)
                .show();
    }

    private void cambiarEstado() {
        if (tarea == null) return;
        boolean completar = !tarea.isCompletada();
        btnCompletar.setEnabled(false);
        repositorio.cambiarEstado(tarea, completar, new TareaRepositorio.Callback<Integer>() {
            @Override
            public void onExito(Integer filas) {
                btnCompletar.setEnabled(true);
                mostrarEstado();
                Toast.makeText(DetalleTareaActivity.this,
                        completar ? R.string.msg_tarea_completada : R.string.msg_tarea_reabierta,
                        Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onError(String mensaje) {
                btnCompletar.setEnabled(true);
                Toast.makeText(DetalleTareaActivity.this, mensaje, Toast.LENGTH_LONG).show();
            }
        });
    }

    private void mostrarEstado() {
        tvEstado.setText(tarea.isCompletada() ? R.string.estado_completada : R.string.estado_pendiente);
        btnCompletar.setText(tarea.isCompletada() ? R.string.btn_reabrir : R.string.btn_completar);
        btnPomodoro.setEnabled(!tarea.isCompletada());
    }

    private void eliminar() {
        btnEliminar.setEnabled(false);
        repositorio.eliminar(tarea, new TareaRepositorio.Callback<Integer>() {
            @Override
            public void onExito(Integer filas) {
                Toast.makeText(DetalleTareaActivity.this, R.string.msg_tarea_eliminada, Toast.LENGTH_SHORT).show();
                finish();
            }

            @Override
            public void onError(String mensaje) {
                btnEliminar.setEnabled(true);
                Toast.makeText(DetalleTareaActivity.this, mensaje, Toast.LENGTH_LONG).show();
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargar();
    }

    private void cargar() {
        repositorio.buscar(idTarea, new TareaRepositorio.Callback<Tarea>() {
            @Override
            public void onExito(Tarea t) {
                tarea = t;
                tvNombre.setText(t.getNombre());
                tvAsignatura.setText(t.getAsignatura());
                tvPrioridad.setText(t.getPrioridad());
                tvPomodoros.setText(getString(R.string.pomodoros_detalle,
                        t.getPomodorosRealizados(), t.getPomodoros()));
                tvFecha.setText(t.getFechaLimite());
                mostrarEstado();
            }

            @Override
            public void onError(String mensaje) {
                Toast.makeText(DetalleTareaActivity.this, mensaje, Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
}
