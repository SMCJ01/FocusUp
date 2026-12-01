package com.udh.focusup.data;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.udh.focusup.model.Tarea;

import java.util.List;

@Dao
public interface TareaDao {

    @Insert
    long insertar(Tarea tarea);

    @Update
    int actualizar(Tarea tarea);

    @Delete
    int eliminar(Tarea tarea);

    @Query("SELECT * FROM tareas WHERE usuarioId = :usuarioId ORDER BY completada ASC, id DESC")
    List<Tarea> listar(int usuarioId);

    @Query("SELECT * FROM tareas WHERE id = :id")
    Tarea buscarPorId(int id);

    @Query("SELECT COUNT(*) FROM tareas WHERE usuarioId = :usuarioId AND LOWER(nombre) = LOWER(:nombre) AND asignatura = :asignatura AND id != :idExcluir")
    int contarRepetidas(int usuarioId, String nombre, String asignatura, int idExcluir);
}
