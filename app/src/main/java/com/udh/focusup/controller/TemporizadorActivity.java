package com.udh.focusup.controller;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.udh.focusup.R;
import com.udh.focusup.data.TareaRepositorio;
import com.udh.focusup.logic.PomodoroReglas;
import com.udh.focusup.model.Tarea;

public class TemporizadorActivity extends AppCompatActivity {

    TextView tvTarea, tvRealizados, tvFase, tvTiempo;
    Spinner spDuracion;
    Button btnIniciar, btnDetener;

    private TareaRepositorio repositorio;
    private Tarea tarea;
    private CountDownTimer contador;

    private boolean enDescanso = false;
    private boolean corriendo = false;
    private long restante;
    private int completadosEnSesion = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_temporizador);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);

        repositorio = new TareaRepositorio(this);

        tvTarea = findViewById(R.id.tvTarea);
        tvRealizados = findViewById(R.id.tvRealizados);
        tvFase = findViewById(R.id.tvFase);
        tvTiempo = findViewById(R.id.tvTiempo);
        spDuracion = findViewById(R.id.spDuracion);
        btnIniciar = findViewById(R.id.btnIniciar);
        btnDetener = findViewById(R.id.btnDetener);

        String[] opciones = new String[PomodoroReglas.DURACIONES_MINUTOS.length];
        for (int i = 0; i < opciones.length; i++) {
            opciones[i] = PomodoroReglas.DURACIONES_MINUTOS[i] + " minutos";
        }
        spDuracion.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, opciones));
        spDuracion.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (!corriendo && !enDescanso) {
                    prepararPomodoro();
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        btnIniciar.setEnabled(false);
        btnIniciar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (corriendo) {
                    pausar();
                } else {
                    iniciar();
                }
            }
        });

        btnDetener.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                detener();
            }
        });

        prepararPomodoro();
        cargarTarea(getIntent().getIntExtra("id", 0));
    }

    private void cargarTarea(int id) {
        repositorio.buscar(id, new TareaRepositorio.Callback<Tarea>() {
            @Override
            public void onExito(Tarea t) {
                tarea = t;
                tvTarea.setText(t.getNombre());
                mostrarRealizados();
                btnIniciar.setEnabled(true);
            }

            @Override
            public void onError(String mensaje) {
                Toast.makeText(TemporizadorActivity.this, mensaje, Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }

    private void mostrarRealizados() {
        tvRealizados.setText(getString(R.string.pomodoros_realizados,
                tarea.getPomodorosRealizados(), tarea.getPomodoros()));
    }

    private int minutosElegidos() {
        return PomodoroReglas.DURACIONES_MINUTOS[spDuracion.getSelectedItemPosition()];
    }

    private void prepararPomodoro() {
        enDescanso = false;
        restante = PomodoroReglas.aMilisegundos(minutosElegidos());
        tvFase.setText(R.string.fase_pomodoro);
        tvTiempo.setText(PomodoroReglas.formatear(restante));
        btnIniciar.setText(R.string.btn_iniciar);
        spDuracion.setEnabled(true);
    }

    private void iniciar() {
        corriendo = true;
        spDuracion.setEnabled(false);
        btnIniciar.setText(R.string.btn_pausar);
        contador = new CountDownTimer(restante, 250) {
            @Override
            public void onTick(long faltan) {
                restante = faltan;
                tvTiempo.setText(PomodoroReglas.formatear(faltan));
            }

            @Override
            public void onFinish() {
                corriendo = false;
                restante = 0;
                tvTiempo.setText(PomodoroReglas.formatear(0));
                if (enDescanso) {
                    terminarDescanso();
                } else {
                    terminarPomodoro();
                }
            }
        }.start();
    }

    private void pausar() {
        if (contador != null) contador.cancel();
        corriendo = false;
        btnIniciar.setText(R.string.btn_reanudar);
    }

    private void detener() {
        if (contador != null) contador.cancel();
        boolean estabaEnPomodoro = !enDescanso && (corriendo
                || restante < PomodoroReglas.aMilisegundos(minutosElegidos()));
        corriendo = false;
        prepararPomodoro();
        if (estabaEnPomodoro) {
            Toast.makeText(this, R.string.msg_pomodoro_detenido, Toast.LENGTH_SHORT).show();
        }
    }

    private void terminarPomodoro() {
        completadosEnSesion++;
        repositorio.sumarPomodoro(tarea, new TareaRepositorio.Callback<Integer>() {
            @Override
            public void onExito(Integer filas) {
                mostrarRealizados();
                Toast.makeText(TemporizadorActivity.this, R.string.msg_pomodoro_completado, Toast.LENGTH_LONG).show();
            }

            @Override
            public void onError(String mensaje) {
                Toast.makeText(TemporizadorActivity.this, mensaje, Toast.LENGTH_LONG).show();
            }
        });
        int minutos = PomodoroReglas.minutosDeDescanso(completadosEnSesion);
        enDescanso = true;
        restante = PomodoroReglas.aMilisegundos(minutos);
        tvFase.setText(minutos == PomodoroReglas.DESCANSO_LARGO
                ? R.string.fase_descanso_largo : R.string.fase_descanso_corto);
        tvTiempo.setText(PomodoroReglas.formatear(restante));
        iniciar();
    }

    private void terminarDescanso() {
        Toast.makeText(this, R.string.msg_descanso_terminado, Toast.LENGTH_SHORT).show();
        prepararPomodoro();
    }

    @Override
    protected void onDestroy() {
        if (contador != null) contador.cancel();
        super.onDestroy();
    }
}
