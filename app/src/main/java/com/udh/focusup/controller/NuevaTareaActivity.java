package com.udh.focusup.controller;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.udh.focusup.R;

public class NuevaTareaActivity extends AppCompatActivity {

    EditText etNombreTarea, etPomodoros;
    Spinner spAsignatura;
    RadioGroup rgPrioridad;
    Switch swRecordatorio;
    Button btnGuardar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nueva_tarea);

        etNombreTarea = findViewById(R.id.etNombreTarea);
        spAsignatura = findViewById(R.id.spAsignatura);
        rgPrioridad = findViewById(R.id.rgPrioridad);
        etPomodoros = findViewById(R.id.etPomodoros);
        swRecordatorio = findViewById(R.id.swRecordatorio);
        btnGuardar = findViewById(R.id.btnGuardar);

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                guardar();
            }
        });
    }

    private void guardar() {
        String nombre = etNombreTarea.getText().toString().trim();
        String pomodoros = etPomodoros.getText().toString().trim();
        boolean valido = true;

        if (nombre.isEmpty()) {
            etNombreTarea.setError(getString(R.string.error_campo_vacio));
            valido = false;
        }

        if (pomodoros.isEmpty()) {
            etPomodoros.setError(getString(R.string.error_campo_vacio));
            valido = false;
        } else if (Integer.parseInt(pomodoros) <= 0) {
            etPomodoros.setError(getString(R.string.error_pomodoros));
            valido = false;
        }

        if (spAsignatura.getSelectedItemPosition() == 0) {
            Toast.makeText(this, R.string.error_asignatura, Toast.LENGTH_SHORT).show();
            valido = false;
        } else if (rgPrioridad.getCheckedRadioButtonId() == -1) {
            Toast.makeText(this, R.string.error_prioridad, Toast.LENGTH_SHORT).show();
            valido = false;
        }

        if (valido) {
            Toast.makeText(this, R.string.msg_tarea_guardada, Toast.LENGTH_SHORT).show();
            finish();
        }
    }
}