package com.udh.focusup.controller;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.udh.focusup.R;

public class DetalleTareaActivity extends AppCompatActivity {

    TextView tvDetalleNombre, tvDetalleAsignatura, tvDetallePrioridad, tvDetallePomodoros, tvDetalleFecha, tvDetalleDescripcion;
    Button btnVolver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_tarea);
        setTitle(R.string.titulo_detalle);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        tvDetalleNombre = findViewById(R.id.tvDetalleNombre);
        tvDetalleAsignatura = findViewById(R.id.tvDetalleAsignatura);
        tvDetallePrioridad = findViewById(R.id.tvDetallePrioridad);
        tvDetallePomodoros = findViewById(R.id.tvDetallePomodoros);
        tvDetalleFecha = findViewById(R.id.tvDetalleFecha);
        tvDetalleDescripcion = findViewById(R.id.tvDetalleDescripcion);
        btnVolver = findViewById(R.id.btnVolver);

        // recibimos los datos que mando TareasActivity
        Bundle datos = getIntent().getExtras();
        if (datos != null) {
            tvDetalleNombre.setText(datos.getString("nombre"));
            tvDetalleAsignatura.setText(datos.getString("asignatura"));
            tvDetallePrioridad.setText(datos.getString("prioridad"));
            tvDetallePomodoros.setText(String.valueOf(datos.getInt("pomodoros")));
            tvDetalleFecha.setText(datos.getString("fecha"));
            tvDetalleDescripcion.setText(datos.getString("descripcion"));
        }

        btnVolver.setOnClickListener(v -> finish());
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
