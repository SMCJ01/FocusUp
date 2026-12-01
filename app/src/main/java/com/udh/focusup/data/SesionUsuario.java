package com.udh.focusup.data;

import android.content.Context;
import android.content.SharedPreferences;

import com.udh.focusup.model.Usuario;

public class SesionUsuario {

    private static final String ARCHIVO = "sesion";
    private static final String CLAVE_ID = "id_usuario";
    private static final String CLAVE_NOMBRE = "nombre_usuario";

    private final SharedPreferences preferencias;

    public SesionUsuario(Context context) {
        preferencias = context.getApplicationContext()
                .getSharedPreferences(ARCHIVO, Context.MODE_PRIVATE);
    }

    public void abrir(Usuario usuario) {
        preferencias.edit()
                .putInt(CLAVE_ID, usuario.getId())
                .putString(CLAVE_NOMBRE, usuario.getNombre())
                .apply();
    }

    public void cerrar() {
        preferencias.edit().clear().apply();
    }

    public boolean estaAbierta() {
        return getIdUsuario() > 0;
    }

    public int getIdUsuario() {
        return preferencias.getInt(CLAVE_ID, 0);
    }

    public String getNombre() {
        return preferencias.getString(CLAVE_NOMBRE, "");
    }
}
