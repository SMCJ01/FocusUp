package com.udh.focusup.data;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.udh.focusup.model.Usuario;

@Dao
public interface UsuarioDao {

    @Insert
    long insertar(Usuario usuario);

    @Query("SELECT * FROM usuarios WHERE correo = :correo LIMIT 1")
    Usuario buscarPorCorreo(String correo);

    @Query("SELECT COUNT(*) FROM usuarios WHERE correo = :correo")
    int contarPorCorreo(String correo);
}
