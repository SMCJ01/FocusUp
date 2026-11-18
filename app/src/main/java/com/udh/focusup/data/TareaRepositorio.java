package com.udh.focusup.data;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;

import com.udh.focusup.model.Tarea;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TareaRepositorio {

    public interface Callback<T> {
        void onExito(T resultado);
        void onError(String mensaje);
    }

    private static final ExecutorService hilos = Executors.newSingleThreadExecutor();

    private final TareaDao dao;
    private final Handler principal = new Handler(Looper.getMainLooper());

    public TareaRepositorio(Context context) {
        dao = FocusUpDatabase.getInstancia(context).tareaDao();
    }

    public void listar(Callback<List<Tarea>> callback) {
        hilos.execute(() -> {
            try {
                List<Tarea> lista = dao.listar();
                principal.post(() -> callback.onExito(lista));
            } catch (Exception e) {
                principal.post(() -> callback.onError("No se pudieron cargar las tareas"));
            }
        });
    }

    public void guardar(Tarea tarea, Callback<Long> callback) {
        hilos.execute(() -> {
            try {
                if (dao.contarRepetidas(tarea.getNombre(), tarea.getAsignatura(), tarea.getId()) > 0) {
                    principal.post(() -> callback.onError("Ya tienes una tarea con ese nombre en esta asignatura"));
                    return;
                }
                long id = dao.insertar(tarea);
                principal.post(() -> callback.onExito(id));
            } catch (Exception e) {
                principal.post(() -> callback.onError("No se pudo guardar la tarea"));
            }
        });
    }
}
