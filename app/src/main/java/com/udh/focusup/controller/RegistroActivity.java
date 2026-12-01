package com.udh.focusup.controller;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.udh.focusup.R;
import com.udh.focusup.data.UsuarioRepositorio;
import com.udh.focusup.logic.UsuarioReglas;
import com.udh.focusup.model.Usuario;

public class RegistroActivity extends AppCompatActivity {

    EditText etNombre, etCorreo, etPassword;
    Spinner spCarrera;
    RadioGroup rgTurno;
    CheckBox cbTerminos;
    Button btnRegistrar;

    private UsuarioRepositorio repositorio;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro);

        repositorio = new UsuarioRepositorio(this);

        etNombre = findViewById(R.id.etNombre);
        etCorreo = findViewById(R.id.etCorreo);
        etPassword = findViewById(R.id.etPassword);
        spCarrera = findViewById(R.id.spCarrera);
        rgTurno = findViewById(R.id.rgTurno);
        cbTerminos = findViewById(R.id.cbTerminos);
        btnRegistrar = findViewById(R.id.btnRegistrar);

        btnRegistrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                registrar();
            }
        });
    }

    private String turnoElegido() {
        int id = rgTurno.getCheckedRadioButtonId();
        if (id == -1) return "";
        RadioButton rb = findViewById(id);
        return rb.getText().toString();
    }

    private void registrar() {
        String nombre = etNombre.getText().toString();
        String correo = etCorreo.getText().toString();
        String password = etPassword.getText().toString();
        String carrera = spCarrera.getSelectedItemPosition() == 0
                ? "" : spCarrera.getSelectedItem().toString();
        String turno = turnoElegido();

        String error = UsuarioReglas.validarRegistro(nombre, correo, password, carrera, turno,
                cbTerminos.isChecked());
        if (error != null) {
            Toast.makeText(this, error, Toast.LENGTH_SHORT).show();
            return;
        }

        btnRegistrar.setEnabled(false);
        repositorio.registrar(nombre, correo, password, carrera, turno,
                new UsuarioRepositorio.Callback<Usuario>() {
                    @Override
                    public void onExito(Usuario usuario) {
                        Toast.makeText(RegistroActivity.this, R.string.msg_registro_ok, Toast.LENGTH_SHORT).show();
                        finish();
                    }

                    @Override
                    public void onError(String mensaje) {
                        btnRegistrar.setEnabled(true);
                        Toast.makeText(RegistroActivity.this, mensaje, Toast.LENGTH_LONG).show();
                    }
                });
    }
}
