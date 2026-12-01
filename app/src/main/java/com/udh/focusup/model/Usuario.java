package com.udh.focusup.model;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(tableName = "usuarios", indices = {@Index(value = "correo", unique = true)})
public class Usuario {

    @PrimaryKey(autoGenerate = true)
    private int id;

    @NonNull
    private String nombre;
    @NonNull
    private String correo;
    @NonNull
    private String passwordHash;
    @NonNull
    private String carrera;
    @NonNull
    private String turno;

    public Usuario(@NonNull String nombre, @NonNull String correo, @NonNull String passwordHash,
                   @NonNull String carrera, @NonNull String turno) {
        this.nombre = nombre;
        this.correo = correo;
        this.passwordHash = passwordHash;
        this.carrera = carrera;
        this.turno = turno;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    @NonNull
    public String getNombre() { return nombre; }
    public void setNombre(@NonNull String nombre) { this.nombre = nombre; }

    @NonNull
    public String getCorreo() { return correo; }
    public void setCorreo(@NonNull String correo) { this.correo = correo; }

    @NonNull
    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(@NonNull String passwordHash) { this.passwordHash = passwordHash; }

    @NonNull
    public String getCarrera() { return carrera; }
    public void setCarrera(@NonNull String carrera) { this.carrera = carrera; }

    @NonNull
    public String getTurno() { return turno; }
    public void setTurno(@NonNull String turno) { this.turno = turno; }
}
