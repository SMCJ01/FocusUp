package com.udh.focusup.controller;

import android.app.DatePickerDialog;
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
import com.udh.focusup.data.TareaRepositorio;
import com.udh.focusup.logic.ResultadoValidacion;
import com.udh.focusup.logic.ResultadoValidacion.Campo;
import com.udh.focusup.logic.TareaReglas;
import com.udh.focusup.model.Tarea;

import java.time.LocalDate;

public class NuevaTareaActivity extends AppCompatActivity {

    EditText etNombreTarea, etPomodoros, etFechaLimite;
    Spinner spAsignatura;
    RadioGroup rgPrioridad;
    Switch swRecordatorio;
    Button btnGuardar;

    private TareaRepositorio repositorio;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nueva_tarea);

        repositorio = new TareaRepositorio(this);

        etNombreTarea = findViewById(R.id.etNombreTarea);
        spAsignatura = findViewById(R.id.spAsignatura);
        rgPrioridad = findViewById(R.id.rgPrioridad);
        etPomodoros = findViewById(R.id.etPomodoros);
        etFechaLimite = findViewById(R.id.etFechaLimite);
        swRecordatorio = findViewById(R.id.swRecordatorio);
        btnGuardar = findViewById(R.id.btnGuardar);

        etFechaLimite.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                elegirFecha();
            }
        });

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                guardar();
            }
        });
    }

    private void elegirFecha() {
        LocalDate hoy = LocalDate.now();
        DatePickerDialog dialogo = new DatePickerDialog(this, (picker, anio, mes, dia) -> {
            LocalDate elegida = LocalDate.of(anio, mes + 1, dia);
            etFechaLimite.setText(elegida.format(TareaReglas.FORMATO_FECHA));
            etFechaLimite.setError(null);
        }, hoy.getYear(), hoy.getMonthValue() - 1, hoy.getDayOfMonth());
        dialogo.show();
    }

    private String prioridadElegida() {
        int id = rgPrioridad.getCheckedRadioButtonId();
        if (id == R.id.rbAlta) return "Alta";
        if (id == R.id.rbMedia) return "Media";
        if (id == R.id.rbBaja) return "Baja";
        return null;
    }

    private void guardar() {
        String nombre = etNombreTarea.getText().toString().trim();
        String asignatura = spAsignatura.getSelectedItemPosition() == 0
                ? "" : spAsignatura.getSelectedItem().toString();
        String prioridad = prioridadElegida();
        String pomodoros = etPomodoros.getText().toString().trim();
        String fecha = etFechaLimite.getText().toString().trim();

        ResultadoValidacion r = TareaReglas.validar(nombre, asignatura, prioridad,
                pomodoros, fecha, LocalDate.now());

        etNombreTarea.setError(r.getError(Campo.NOMBRE));
        etPomodoros.setError(r.getError(Campo.POMODOROS));
        etFechaLimite.setError(r.getError(Campo.FECHA));

        if (r.tieneError(Campo.ASIGNATURA)) {
            Toast.makeText(this, r.getError(Campo.ASIGNATURA), Toast.LENGTH_SHORT).show();
        } else if (r.tieneError(Campo.PRIORIDAD)) {
            Toast.makeText(this, r.getError(Campo.PRIORIDAD), Toast.LENGTH_SHORT).show();
        }

        if (!r.esValido()) {
            return;
        }

        Tarea tarea = new Tarea(nombre, asignatura, prioridad,
                TareaReglas.convertirPomodoros(pomodoros), fecha);

        btnGuardar.setEnabled(false);
        repositorio.guardar(tarea, new TareaRepositorio.Callback<Long>() {
            @Override
            public void onExito(Long id) {
                Toast.makeText(NuevaTareaActivity.this, R.string.msg_tarea_guardada, Toast.LENGTH_SHORT).show();
                finish();
            }

            @Override
            public void onError(String mensaje) {
                btnGuardar.setEnabled(true);
                Toast.makeText(NuevaTareaActivity.this, mensaje, Toast.LENGTH_LONG).show();
            }
        });
    }
}
