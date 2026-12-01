package com.udh.focusup.logic;

import java.util.Locale;

public class PomodoroReglas {

    public static final int[] DURACIONES_MINUTOS = {25, 15, 5};
    public static final int DESCANSO_CORTO = 5;
    public static final int DESCANSO_LARGO = 15;
    public static final int POMODOROS_POR_CICLO = 4;

    private PomodoroReglas() {
    }

    public static int minutosDeDescanso(int pomodorosCompletadosEnSesion) {
        if (pomodorosCompletadosEnSesion > 0
                && pomodorosCompletadosEnSesion % POMODOROS_POR_CICLO == 0) {
            return DESCANSO_LARGO;
        }
        return DESCANSO_CORTO;
    }

    public static long aMilisegundos(int minutos) {
        return minutos * 60_000L;
    }

    public static String formatear(long milisegundos) {
        long segundos = Math.max(0, (milisegundos + 999) / 1000);
        return String.format(Locale.US, "%02d:%02d", segundos / 60, segundos % 60);
    }
}
