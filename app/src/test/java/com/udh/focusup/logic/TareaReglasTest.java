package com.udh.focusup.logic;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import com.udh.focusup.logic.ResultadoValidacion.Campo;

import org.junit.Test;

import java.time.LocalDate;

public class TareaReglasTest {

    private static final LocalDate HOY = LocalDate.of(2026, 11, 17);

    private ResultadoValidacion validar(String nombre, String pomodoros, String fecha) {
        return TareaReglas.validar(nombre, "Cálculo II", "Alta", pomodoros, fecha, HOY);
    }

    @Test
    public void tareaCorrectaPasa() {
        assertTrue(validar("Estudiar para el parcial", "4", "20/11/2026").esValido());
    }

    @Test
    public void fechaDeHoySePermite() {
        assertTrue(validar("Repasar", "2", "17/11/2026").esValido());
    }

    @Test
    public void nombreVacioNoPasa() {
        ResultadoValidacion r = validar("   ", "4", "20/11/2026");
        assertFalse(r.esValido());
        assertTrue(r.tieneError(Campo.NOMBRE));
    }

    @Test
    public void nombreMuyCortoNoPasa() {
        assertTrue(validar("ab", "4", "20/11/2026").tieneError(Campo.NOMBRE));
    }

    @Test
    public void nombreMuyLargoNoPasa() {
        String largo = new String(new char[TareaReglas.MAX_NOMBRE + 1]).replace('\0', 'a');
        assertTrue(validar(largo, "4", "20/11/2026").tieneError(Campo.NOMBRE));
    }

    @Test
    public void pomodorosCeroNoPasa() {
        assertTrue(validar("Estudiar", "0", "20/11/2026").tieneError(Campo.POMODOROS));
    }

    @Test
    public void pomodorosDeMasNoPasa() {
        assertTrue(validar("Estudiar", "13", "20/11/2026").tieneError(Campo.POMODOROS));
    }

    @Test
    public void pomodorosConLetrasNoPasa() {
        assertTrue(validar("Estudiar", "dos", "20/11/2026").tieneError(Campo.POMODOROS));
    }

    @Test
    public void pomodorosEnElLimitePasan() {
        assertTrue(validar("Estudiar", "1", "20/11/2026").esValido());
        assertTrue(validar("Estudiar", "12", "20/11/2026").esValido());
    }

    @Test
    public void fechaPasadaNoPasa() {
        ResultadoValidacion r = validar("Estudiar", "4", "16/11/2026");
        assertEquals("La fecha límite no puede ser anterior a hoy", r.getError(Campo.FECHA));
    }

    @Test
    public void fechaQueNoExisteNoPasa() {
        assertTrue(validar("Estudiar", "4", "31/02/2027").tieneError(Campo.FECHA));
    }

    @Test
    public void fechaMalEscritaNoPasa() {
        assertTrue(validar("Estudiar", "4", "2026-11-20").tieneError(Campo.FECHA));
    }

    @Test
    public void sinAsignaturaNiPrioridadNoPasa() {
        ResultadoValidacion r = TareaReglas.validar("Estudiar", "", null, "4", "20/11/2026", HOY);
        assertTrue(r.tieneError(Campo.ASIGNATURA));
        assertTrue(r.tieneError(Campo.PRIORIDAD));
    }

    @Test
    public void prioridadInventadaNoPasa() {
        ResultadoValidacion r = TareaReglas.validar("Estudiar", "Física II", "Urgente", "4", "20/11/2026", HOY);
        assertTrue(r.tieneError(Campo.PRIORIDAD));
    }

    @Test
    public void convertirPomodorosConTextoDevuelveNull() {
        assertNull(TareaReglas.convertirPomodoros("abc"));
    }
}
