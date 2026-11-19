package com.udh.focusup.controller;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.udh.focusup.R;
import com.udh.focusup.data.TareaRepositorio;
import com.udh.focusup.model.Tarea;

public class DetalleTareaActivity extends AppCompatActivity {

    TextView tvNombre, tvAsignatura, tvPrioridad, tvPomodoros, tvFecha;
    Button btnVolver;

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
        btnVolver = findViewById(R.id.btnVolver);

        btnVolver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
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
                tvPomodoros.setText(String.valueOf(t.getPomodoros()));
                tvFecha.setText(t.getFechaLimite());
            }

            @Override
            public void onError(String mensaje) {
                Toast.makeText(DetalleTareaActivity.this, mensaje, Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
}
