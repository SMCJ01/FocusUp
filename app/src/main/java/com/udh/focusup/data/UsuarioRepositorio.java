package com.udh.focusup.data;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;

import com.udh.focusup.logic.UsuarioReglas;
import com.udh.focusup.model.Usuario;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class UsuarioRepositorio {

    public interface Callback<T> {
        void onExito(T resultado);
        void onError(String mensaje);
    }

    private static final ExecutorService hilos = Executors.newSingleThreadExecutor();

    private final UsuarioDao dao;
    private final Handler principal = new Handler(Looper.getMainLooper());

    public UsuarioRepositorio(Context context) {
        dao = FocusUpDatabase.getInstancia(context).usuarioDao();
    }

    public void registrar(String nombre, String correo, String password, String carrera,
                          String turno, Callback<Usuario> callback) {
        hilos.execute(() -> {
            try {
                String c = UsuarioReglas.normalizarCorreo(correo);
                if (dao.contarPorCorreo(c) > 0) {
                    principal.post(() -> callback.onError("Ya existe una cuenta con ese correo"));
                    return;
                }
                Usuario usuario = new Usuario(nombre.trim(), c, UsuarioReglas.cifrar(password),
                        carrera, turno);
                usuario.setId((int) dao.insertar(usuario));
                principal.post(() -> callback.onExito(usuario));
            } catch (Exception e) {
                principal.post(() -> callback.onError("No se pudo crear la cuenta"));
            }
        });
    }

    public void iniciarSesion(String correo, String password, Callback<Usuario> callback) {
        hilos.execute(() -> {
            try {
                Usuario usuario = dao.buscarPorCorreo(UsuarioReglas.normalizarCorreo(correo));
                if (usuario == null || !usuario.getPasswordHash().equals(UsuarioReglas.cifrar(password))) {
                    principal.post(() -> callback.onError("Correo o contraseña incorrectos"));
                    return;
                }
                principal.post(() -> callback.onExito(usuario));
            } catch (Exception e) {
                principal.post(() -> callback.onError("No se pudo iniciar sesión"));
            }
        });
    }
}
