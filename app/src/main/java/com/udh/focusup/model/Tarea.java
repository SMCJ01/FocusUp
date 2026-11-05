package com.udh.focusup.model;

public class Tarea {

    private String nombre;
    private String asignatura;
    private String prioridad;
    private int pomodoros;
    private String fechaLimite;
    private String descripcion;

    public Tarea(String nombre, String asignatura, String prioridad, int pomodoros, String fechaLimite, String descripcion) {
        this.nombre = nombre;
        this.asignatura = asignatura;
        this.prioridad = prioridad;
        this.pomodoros = pomodoros;
        this.fechaLimite = fechaLimite;
        this.descripcion = descripcion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getAsignatura() {
        return asignatura;
    }

    public void setAsignatura(String asignatura) {
        this.asignatura = asignatura;
    }

    public String getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(String prioridad) {
        this.prioridad = prioridad;
    }

    public int getPomodoros() {
        return pomodoros;
    }

    public void setPomodoros(int pomodoros) {
        this.pomodoros = pomodoros;
    }

    public String getFechaLimite() {
        return fechaLimite;
    }

    public void setFechaLimite(String fechaLimite) {
        this.fechaLimite = fechaLimite;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
