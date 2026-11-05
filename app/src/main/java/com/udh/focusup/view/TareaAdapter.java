package com.udh.focusup.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.udh.focusup.R;
import com.udh.focusup.model.Tarea;

import java.util.ArrayList;

public class TareaAdapter extends RecyclerView.Adapter<TareaAdapter.TareaViewHolder> {

    // interface para avisar a la activity cuando se pulsa una tarea
    public interface OnItemClickListener {
        void onItemClick(Tarea tarea);
    }

    private ArrayList<Tarea> lista;
    private OnItemClickListener listener;

    public TareaAdapter(ArrayList<Tarea> lista, OnItemClickListener listener) {
        this.lista = lista;
        this.listener = listener;
    }

    @NonNull
    @Override
    public TareaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_tarea, parent, false);
        return new TareaViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull TareaViewHolder holder, int position) {
        Tarea tarea = lista.get(position);
        holder.tvNombreTarea.setText(tarea.getNombre());
        holder.tvAsignaturaTarea.setText(tarea.getAsignatura());
        holder.tvPrioridadTarea.setText(holder.itemView.getContext().getString(R.string.item_prioridad, tarea.getPrioridad()));
        holder.tvPomodorosTarea.setText(holder.itemView.getContext().getString(R.string.item_pomodoros, tarea.getPomodoros()));

        holder.itemView.setOnClickListener(v -> listener.onItemClick(tarea));
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    public static class TareaViewHolder extends RecyclerView.ViewHolder {

        TextView tvNombreTarea, tvAsignaturaTarea, tvPrioridadTarea, tvPomodorosTarea;

        public TareaViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombreTarea = itemView.findViewById(R.id.tvNombreTarea);
            tvAsignaturaTarea = itemView.findViewById(R.id.tvAsignaturaTarea);
            tvPrioridadTarea = itemView.findViewById(R.id.tvPrioridadTarea);
            tvPomodorosTarea = itemView.findViewById(R.id.tvPomodorosTarea);
        }
    }
}
