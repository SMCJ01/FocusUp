package com.udh.focusup.controller;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;

import com.udh.focusup.R;

public class NuevaTareaActivity extends AppCompatActivity {

    EditText etNombreTarea, etPomodoros, etFechaLimite, etDescripcion;
    Spinner spAsignatura;
    RadioGroup rgPrioridad;
    SwitchCompat swRecordatorio;
    Button btnGuardar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nueva_tarea);
        setTitle(R.string.titulo_nueva_tarea);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        etNombreTarea = findViewById(R.id.etNombreTarea);
        spAsignatura = findViewById(R.id.spAsignatura);
        rgPrioridad = findViewById(R.id.rgPrioridad);
        etPomodoros = findViewById(R.id.etPomodoros);
        etFechaLimite = findViewById(R.id.etFechaLimite);
        etDescripcion = findViewById(R.id.etDescripcion);
        swRecordatorio = findViewById(R.id.swRecordatorio);
        btnGuardar = findViewById(R.id.btnGuardar);

        btnGuardar.setOnClickListener(v -> guardar());
    }

    private void guardar() {
        String nombre = etNombreTarea.getText().toString().trim();
        String pomodoros = etPomodoros.getText().toString().trim();
        String fecha = etFechaLimite.getText().toString().trim();

        if (nombre.isEmpty()) {
            etNombreTarea.setError(getString(R.string.error_campo_vacio));
            return;
        }
        if (spAsignatura.getSelectedItemPosition() == 0) {
            Toast.makeText(this, R.string.msg_elija_asignatura, Toast.LENGTH_SHORT).show();
            return;
        }
        if (rgPrioridad.getCheckedRadioButtonId() == -1) {
            Toast.makeText(this, R.string.msg_elija_prioridad, Toast.LENGTH_SHORT).show();
            return;
        }
        if (pomodoros.isEmpty()) {
            etPomodoros.setError(getString(R.string.error_campo_vacio));
            return;
        }
        if (fecha.isEmpty()) {
            etFechaLimite.setError(getString(R.string.error_campo_vacio));
            return;
        }

        // en el siguiente hito se guardara con Room
        Toast.makeText(this, getString(R.string.msg_tarea_guardada, nombre), Toast.LENGTH_LONG).show();
        finish();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
