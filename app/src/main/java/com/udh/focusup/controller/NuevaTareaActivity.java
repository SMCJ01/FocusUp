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
                String nombre = etNombreTarea.getText().toString();
                String pomodoros = etPomodoros.getText().toString();

                // validamos que no haya campos vacios
                if (nombre.isEmpty() || pomodoros.isEmpty()
                        || spAsignatura.getSelectedItemPosition() == 0
                        || rgPrioridad.getCheckedRadioButtonId() == -1) {
                    Toast.makeText(NuevaTareaActivity.this, R.string.msg_complete_campos, Toast.LENGTH_SHORT).show();
                } else {
                    // todavia no se guarda en base de datos
                    Toast.makeText(NuevaTareaActivity.this, R.string.msg_tarea_guardada, Toast.LENGTH_SHORT).show();
                    finish();
                }
            }
        });
    }
}
