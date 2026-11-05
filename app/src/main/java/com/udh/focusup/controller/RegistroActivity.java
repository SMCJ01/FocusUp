package com.udh.focusup.controller;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.udh.focusup.R;

public class RegistroActivity extends AppCompatActivity {

    EditText etNombre, etCorreoRegistro, etPasswordRegistro;
    Spinner spCarrera;
    RadioGroup rgTurno;
    CheckBox cbTerminos;
    Button btnRegistrar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro);
        setTitle(R.string.titulo_registro);
        // flecha para regresar
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        etNombre = findViewById(R.id.etNombre);
        etCorreoRegistro = findViewById(R.id.etCorreoRegistro);
        etPasswordRegistro = findViewById(R.id.etPasswordRegistro);
        spCarrera = findViewById(R.id.spCarrera);
        rgTurno = findViewById(R.id.rgTurno);
        cbTerminos = findViewById(R.id.cbTerminos);
        btnRegistrar = findViewById(R.id.btnRegistrar);

        btnRegistrar.setOnClickListener(v -> registrar());
    }

    private void registrar() {
        String nombre = etNombre.getText().toString().trim();
        String correo = etCorreoRegistro.getText().toString().trim();
        String password = etPasswordRegistro.getText().toString().trim();

        if (nombre.isEmpty()) {
            etNombre.setError(getString(R.string.error_campo_vacio));
            return;
        }
        if (correo.isEmpty()) {
            etCorreoRegistro.setError(getString(R.string.error_campo_vacio));
            return;
        }
        if (password.isEmpty()) {
            etPasswordRegistro.setError(getString(R.string.error_campo_vacio));
            return;
        }
        // la posicion 0 es "-- Seleccione --"
        if (spCarrera.getSelectedItemPosition() == 0) {
            Toast.makeText(this, R.string.msg_elija_carrera, Toast.LENGTH_SHORT).show();
            return;
        }
        if (rgTurno.getCheckedRadioButtonId() == -1) {
            Toast.makeText(this, R.string.msg_elija_turno, Toast.LENGTH_SHORT).show();
            return;
        }
        if (!cbTerminos.isChecked()) {
            Toast.makeText(this, R.string.msg_acepte_terminos, Toast.LENGTH_SHORT).show();
            return;
        }

        // todavia no se guarda en ninguna parte
        Toast.makeText(this, getString(R.string.msg_registro_ok, nombre), Toast.LENGTH_LONG).show();
        finish();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
