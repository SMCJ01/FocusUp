package com.udh.focusup.controller;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.udh.focusup.R;

public class DetalleTareaActivity extends AppCompatActivity {

    TextView tvNombre, tvAsignatura, tvPrioridad, tvPomodoros;
    Button btnVolver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_tarea);

        tvNombre = findViewById(R.id.tvNombre);
        tvAsignatura = findViewById(R.id.tvAsignatura);
        tvPrioridad = findViewById(R.id.tvPrioridad);
        tvPomodoros = findViewById(R.id.tvPomodoros);
        btnVolver = findViewById(R.id.btnVolver);

        // recibimos los datos de la tarea
        tvNombre.setText(getIntent().getStringExtra("nombre"));
        tvAsignatura.setText(getIntent().getStringExtra("asignatura"));
        tvPrioridad.setText(getIntent().getStringExtra("prioridad"));
        tvPomodoros.setText(String.valueOf(getIntent().getIntExtra("pomodoros", 0)));

        btnVolver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }
}
