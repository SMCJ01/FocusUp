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
import java.util.List;

public class TareaAdapter extends RecyclerView.Adapter<TareaAdapter.ViewHolder> {

    public interface OnItemClickListener {
        void onItemClick(Tarea tarea);
    }

    private final List<Tarea> lista = new ArrayList<>();
    private final OnItemClickListener listener;

    public TareaAdapter(OnItemClickListener listener) {
        this.listener = listener;
    }

    public void actualizar(List<Tarea> nuevas) {
        lista.clear();
        lista.addAll(nuevas);
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombre, tvAsignatura, tvPrioridad, tvEstado;

        public ViewHolder(View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvNombre);
            tvAsignatura = itemView.findViewById(R.id.tvAsignatura);
            tvPrioridad = itemView.findViewById(R.id.tvPrioridad);
            tvEstado = itemView.findViewById(R.id.tvEstado);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_tarea, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Tarea t = lista.get(position);
        holder.tvNombre.setText(t.getNombre());
        holder.tvAsignatura.setText(t.getAsignatura());
        holder.tvPrioridad.setText("Prioridad: " + t.getPrioridad());
        holder.tvEstado.setText(t.isCompletada() ? R.string.estado_completada : R.string.estado_pendiente);

        holder.itemView.setOnClickListener(v -> listener.onItemClick(t));
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }
}
