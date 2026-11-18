package com.udh.focusup.logic;

import java.util.EnumMap;
import java.util.Map;

public class ResultadoValidacion {

    public enum Campo { NOMBRE, ASIGNATURA, PRIORIDAD, POMODOROS, FECHA }

    private final Map<Campo, String> errores = new EnumMap<>(Campo.class);

    void agregarError(Campo campo, String mensaje) {
        errores.put(campo, mensaje);
    }

    public boolean esValido() {
        return errores.isEmpty();
    }

    public String getError(Campo campo) {
        return errores.get(campo);
    }

    public boolean tieneError(Campo campo) {
        return errores.containsKey(campo);
    }
}
