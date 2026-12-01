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

    public void listar(int usuarioId, Callback<List<Tarea>> callback) {
        hilos.execute(() -> {
            try {
                List<Tarea> lista = dao.listar(usuarioId);
                principal.post(() -> callback.onExito(lista));
            } catch (Exception e) {
                principal.post(() -> callback.onError("No se pudieron cargar las tareas"));
            }
        });
    }

    public void guardar(Tarea tarea, Callback<Long> callback) {
        hilos.execute(() -> {
            try {
                if (dao.contarRepetidas(tarea.getUsuarioId(), tarea.getNombre(), tarea.getAsignatura(), tarea.getId()) > 0) {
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

    public void buscar(int id, Callback<Tarea> callback) {
        hilos.execute(() -> {
            try {
                Tarea tarea = dao.buscarPorId(id);
                if (tarea == null) {
                    principal.post(() -> callback.onError("La tarea ya no existe"));
                    return;
                }
                principal.post(() -> callback.onExito(tarea));
            } catch (Exception e) {
                principal.post(() -> callback.onError("No se pudo cargar la tarea"));
            }
        });
    }

    public void actualizar(Tarea tarea, Callback<Integer> callback) {
        hilos.execute(() -> {
            try {
                if (dao.contarRepetidas(tarea.getUsuarioId(), tarea.getNombre(), tarea.getAsignatura(), tarea.getId()) > 0) {
                    principal.post(() -> callback.onError("Ya tienes una tarea con ese nombre en esta asignatura"));
                    return;
                }
                int filas = dao.actualizar(tarea);
                principal.post(() -> callback.onExito(filas));
            } catch (Exception e) {
                principal.post(() -> callback.onError("No se pudo actualizar la tarea"));
            }
        });
    }

    public void cambiarEstado(Tarea tarea, boolean completada, Callback<Integer> callback) {
        hilos.execute(() -> {
            try {
                tarea.setCompletada(completada);
                int filas = dao.actualizar(tarea);
                principal.post(() -> callback.onExito(filas));
            } catch (Exception e) {
                tarea.setCompletada(!completada);
                principal.post(() -> callback.onError("No se pudo cambiar el estado de la tarea"));
            }
        });
    }

    public void sumarPomodoro(Tarea tarea, Callback<Integer> callback) {
        hilos.execute(() -> {
            try {
                tarea.setPomodorosRealizados(tarea.getPomodorosRealizados() + 1);
                int filas = dao.actualizar(tarea);
                principal.post(() -> callback.onExito(filas));
            } catch (Exception e) {
                tarea.setPomodorosRealizados(tarea.getPomodorosRealizados() - 1);
                principal.post(() -> callback.onError("No se pudo guardar el pomodoro"));
            }
        });
    }

    public void eliminar(Tarea tarea, Callback<Integer> callback) {
        hilos.execute(() -> {
            try {
                int filas = dao.eliminar(tarea);
                principal.post(() -> callback.onExito(filas));
            } catch (Exception e) {
                principal.post(() -> callback.onError("No se pudo eliminar la tarea"));
            }
        });
    }
}
