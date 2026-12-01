package com.udh.focusup.model;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(tableName = "tareas",
        foreignKeys = @ForeignKey(entity = Usuario.class, parentColumns = "id",
                childColumns = "usuarioId", onDelete = ForeignKey.CASCADE),
        indices = {@Index("usuarioId")})
public class Tarea {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private int usuarioId;

    @NonNull
    private String nombre;
    @NonNull
    private String asignatura;
    @NonNull
    private String prioridad;
    private int pomodoros;
    private int pomodorosRealizados;
    @NonNull
    private String fechaLimite;
    private boolean completada;

    public Tarea(@NonNull String nombre, @NonNull String asignatura, @NonNull String prioridad,
                 int pomodoros, @NonNull String fechaLimite) {
        this.nombre = nombre;
        this.asignatura = asignatura;
        this.prioridad = prioridad;
        this.pomodoros = pomodoros;
        this.fechaLimite = fechaLimite;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUsuarioId() { return usuarioId; }
    public void setUsuarioId(int usuarioId) { this.usuarioId = usuarioId; }

    @NonNull
    public String getNombre() { return nombre; }
    public void setNombre(@NonNull String nombre) { this.nombre = nombre; }

    @NonNull
    public String getAsignatura() { return asignatura; }
    public void setAsignatura(@NonNull String asignatura) { this.asignatura = asignatura; }

    @NonNull
    public String getPrioridad() { return prioridad; }
    public void setPrioridad(@NonNull String prioridad) { this.prioridad = prioridad; }

    public int getPomodoros() { return pomodoros; }
    public void setPomodoros(int pomodoros) { this.pomodoros = pomodoros; }

    public int getPomodorosRealizados() { return pomodorosRealizados; }
    public void setPomodorosRealizados(int pomodorosRealizados) { this.pomodorosRealizados = pomodorosRealizados; }

    @NonNull
    public String getFechaLimite() { return fechaLimite; }
    public void setFechaLimite(@NonNull String fechaLimite) { this.fechaLimite = fechaLimite; }

    public boolean isCompletada() { return completada; }
    public void setCompletada(boolean completada) { this.completada = completada; }
}
