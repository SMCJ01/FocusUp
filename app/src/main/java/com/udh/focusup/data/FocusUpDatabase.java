package com.udh.focusup.data;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.udh.focusup.model.Tarea;
import com.udh.focusup.model.Usuario;

@Database(entities = {Usuario.class, Tarea.class}, version = 3, exportSchema = false)
public abstract class FocusUpDatabase extends RoomDatabase {

    private static volatile FocusUpDatabase instancia;

    public abstract TareaDao tareaDao();

    public abstract UsuarioDao usuarioDao();

    public static FocusUpDatabase getInstancia(Context context) {
        if (instancia == null) {
            synchronized (FocusUpDatabase.class) {
                if (instancia == null) {
                    instancia = Room.databaseBuilder(context.getApplicationContext(),
                            FocusUpDatabase.class, "focusup.db")
                            .fallbackToDestructiveMigration(true)
                            .build();
                }
            }
        }
        return instancia;
    }
}
