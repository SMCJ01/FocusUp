package com.udh.focusup.controller;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.udh.focusup.R;
import com.udh.focusup.data.SesionUsuario;
import com.udh.focusup.data.UsuarioRepositorio;
import com.udh.focusup.logic.UsuarioReglas;
import com.udh.focusup.model.Usuario;

public class LoginActivity extends AppCompatActivity {

    EditText etCorreo, etPassword;
    Button btnIngresar, btnIrRegistro;

    private UsuarioRepositorio repositorio;
    private SesionUsuario sesion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        sesion = new SesionUsuario(this);
        if (sesion.estaAbierta()) {
            irAlInicio();
            return;
        }

        setContentView(R.layout.activity_login);
        repositorio = new UsuarioRepositorio(this);

        etCorreo = findViewById(R.id.etCorreo);
        etPassword = findViewById(R.id.etPassword);
        btnIngresar = findViewById(R.id.btnIngresar);
        btnIrRegistro = findViewById(R.id.btnIrRegistro);

        btnIngresar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ingresar();
            }
        });

        btnIrRegistro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(LoginActivity.this, RegistroActivity.class);
                startActivity(intent);
            }
        });
    }

    private void ingresar() {
        String correo = etCorreo.getText().toString();
        String password = etPassword.getText().toString();

        String error = UsuarioReglas.validarIngreso(correo, password);
        if (error != null) {
            Toast.makeText(this, error, Toast.LENGTH_SHORT).show();
            return;
        }

        btnIngresar.setEnabled(false);
        repositorio.iniciarSesion(correo, password, new UsuarioRepositorio.Callback<Usuario>() {
            @Override
            public void onExito(Usuario usuario) {
                sesion.abrir(usuario);
                irAlInicio();
            }

            @Override
            public void onError(String mensaje) {
                btnIngresar.setEnabled(true);
                Toast.makeText(LoginActivity.this, mensaje, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void irAlInicio() {
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }
}
