package com.udh.focusup.controller;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.udh.focusup.R;

public class RegistroActivity extends AppCompatActivity {

    EditText etNombre, etCorreo, etPassword;
    Spinner spCarrera;
    RadioGroup rgTurno;
    CheckBox cbTerminos;
    Button btnRegistrar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro);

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
                String nombre = etNombre.getText().toString();
                String correo = etCorreo.getText().toString();
                String password = etPassword.getText().toString();

                // validamos que no haya campos vacios
                if (nombre.isEmpty() || correo.isEmpty() || password.isEmpty()
                        || spCarrera.getSelectedItemPosition() == 0
                        || rgTurno.getCheckedRadioButtonId() == -1
                        || !cbTerminos.isChecked()) {
                    Toast.makeText(RegistroActivity.this, R.string.msg_complete_campos, Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(RegistroActivity.this, R.string.msg_registro_ok, Toast.LENGTH_SHORT).show();
                    finish();
                }
            }
        });
    }
}
