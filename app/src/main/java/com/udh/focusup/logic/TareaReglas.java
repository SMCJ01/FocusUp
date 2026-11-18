package com.udh.focusup.logic;

import com.udh.focusup.logic.ResultadoValidacion.Campo;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Arrays;
import java.util.List;

public class TareaReglas {

    public static final int MIN_NOMBRE = 3;
    public static final int MAX_NOMBRE = 50;
    public static final int MIN_POMODOROS = 1;
    public static final int MAX_POMODOROS = 12;
    public static final List<String> PRIORIDADES = Arrays.asList("Alta", "Media", "Baja");

    public static final DateTimeFormatter FORMATO_FECHA =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    private TareaReglas() {
    }

    public static ResultadoValidacion validar(String nombre, String asignatura, String prioridad,
                                              String pomodoros, String fecha, LocalDate hoy) {
        ResultadoValidacion r = new ResultadoValidacion();

        String n = nombre == null ? "" : nombre.trim();
        if (n.isEmpty()) {
            r.agregarError(Campo.NOMBRE, "Este campo es obligatorio");
        } else if (n.length() < MIN_NOMBRE || n.length() > MAX_NOMBRE) {
            r.agregarError(Campo.NOMBRE, "El nombre debe tener entre " + MIN_NOMBRE + " y " + MAX_NOMBRE + " caracteres");
        }

        if (asignatura == null || asignatura.trim().isEmpty()) {
            r.agregarError(Campo.ASIGNATURA, "Selecciona una asignatura");
        }

        if (prioridad == null || !PRIORIDADES.contains(prioridad)) {
            r.agregarError(Campo.PRIORIDAD, "Selecciona la prioridad");
        }

        Integer p = convertirPomodoros(pomodoros);
        if (pomodoros == null || pomodoros.trim().isEmpty()) {
            r.agregarError(Campo.POMODOROS, "Este campo es obligatorio");
        } else if (p == null || p < MIN_POMODOROS || p > MAX_POMODOROS) {
            r.agregarError(Campo.POMODOROS, "Ingresa entre " + MIN_POMODOROS + " y " + MAX_POMODOROS + " pomodoros");
        }

        LocalDate f = convertirFecha(fecha);
        if (fecha == null || fecha.trim().isEmpty()) {
            r.agregarError(Campo.FECHA, "Este campo es obligatorio");
        } else if (f == null) {
            r.agregarError(Campo.FECHA, "Usa el formato dd/mm/aaaa");
        } else if (f.isBefore(hoy)) {
            r.agregarError(Campo.FECHA, "La fecha límite no puede ser anterior a hoy");
        }

        return r;
    }

    public static Integer convertirPomodoros(String texto) {
        if (texto == null) return null;
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public static LocalDate convertirFecha(String texto) {
        if (texto == null) return null;
        try {
            return LocalDate.parse(texto.trim(), FORMATO_FECHA);
        } catch (DateTimeParseException e) {
            return null;
        }
    }
}
