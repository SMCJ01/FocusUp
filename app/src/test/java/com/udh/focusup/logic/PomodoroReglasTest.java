package com.udh.focusup.logic;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class PomodoroReglasTest {

    @Test
    public void despuesDelPrimerPomodoroTocaDescansoCorto() {
        assertEquals(5, PomodoroReglas.minutosDeDescanso(1));
    }

    @Test
    public void despuesDelCuartoPomodoroTocaDescansoLargo() {
        assertEquals(15, PomodoroReglas.minutosDeDescanso(4));
    }

    @Test
    public void despuesDelOctavoPomodoroTocaDescansoLargo() {
        assertEquals(15, PomodoroReglas.minutosDeDescanso(8));
    }

    @Test
    public void veinticincoMinutosSeMuestranCompletos() {
        assertEquals("25:00", PomodoroReglas.formatear(PomodoroReglas.aMilisegundos(25)));
    }

    @Test
    public void tiempoSeRedondeaAlSegundoSiguiente() {
        assertEquals("00:01", PomodoroReglas.formatear(400));
    }

    @Test
    public void tiempoNegativoSeMuestraEnCero() {
        assertEquals("00:00", PomodoroReglas.formatear(-1000));
    }
}
