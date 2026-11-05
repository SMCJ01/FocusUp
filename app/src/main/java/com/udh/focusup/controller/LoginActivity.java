package com.udh.focusup.controller;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.udh.focusup.R;

public class LoginActivity extends AppCompatActivity {

    EditText etCorreo, etPassword;
    CheckBox cbRecordar;
    Button btnIngresar, btnIrRegistro;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etCorreo = findViewById(R.id.etCorreo);
        etPassword = findViewById(R.id.etPassword);
        cbRecordar = findViewById(R.id.cbRecordar);
        btnIngresar = findViewById(R.id.btnIngresar);
        btnIrRegistro = findViewById(R.id.btnIrRegistro);

        btnIngresar.setOnClickListener(v -> ingresar());

        btnIrRegistro.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, RegistroActivity.class);
            startActivity(intent);
        });
    }

    private void ingresar() {
        String correo = etCorreo.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (correo.isEmpty()) {
            etCorreo.setError(getString(R.string.error_campo_vacio));
        }
        if (password.isEmpty()) {
            etPassword.setError(getString(R.string.error_campo_vacio));
        }
        if (correo.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, R.string.msg_complete_campos, Toast.LENGTH_SHORT).show();
            return;
        }

        // por ahora no se valida con base de datos, solo pasamos a la pantalla de inicio
        String nombre = correo;
        if (correo.contains("@")) {
            nombre = correo.substring(0, correo.indexOf("@"));
        }

        Intent intent = new Intent(LoginActivity.this, MainActivity.class);
        intent.putExtra("nombre", nombre);
        startActivity(intent);
        finish();
    }
}
