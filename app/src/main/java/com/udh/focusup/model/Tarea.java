package com.udh.focusup.model;

public class Tarea {
    private String nombre;
    private String asignatura;
    private String prioridad;
    private int pomodoros;
    private String fechaLimite;

    public Tarea(String nombre, String asignatura, String prioridad, int pomodoros, String fechaLimite) {
        this.nombre = nombre;
        this.asignatura = asignatura;
        this.prioridad = prioridad;
        this.pomodoros = pomodoros;
        this.fechaLimite = fechaLimite;
    }

    public String getNombre() { return nombre; }
    public String getAsignatura() { return asignatura; }
    public String getPrioridad() { return prioridad; }
    public int getPomodoros() { return pomodoros; }
    public String getFechaLimite() { return fechaLimite; }
}