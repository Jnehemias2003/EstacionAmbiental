package com.example.estacionambiental;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MainAdapter extends RecyclerView.Adapter<MainAdapter.MainViewHolder> {
    private final List<MainModel> lista = new ArrayList<>();

    public void setItems(List<MainModel> nuevos) {
        lista.clear();
        lista.addAll(nuevos);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public MainViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.main_item, parent, false);
        return new MainViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull MainViewHolder holder, int position) {
        MainModel dato = lista.get(position);
        long fecha = dato.getFecha();

        if (fecha > 0) {
            String fechaFormateada = new java.text.SimpleDateFormat(
                    "dd/MM/yyyy HH:mm:ss",
                    java.util.Locale.getDefault()
            ).format(new java.util.Date(fecha));

            holder.fecha.setText(fechaFormateada);
        } else {
            holder.fecha.setText("Registro ambiental");
        }
        holder.temperatura.setText(String.format(Locale.getDefault(), "Temp. %.1f °C", dato.getTemperatura_c()));
        holder.humedad.setText(String.format(Locale.getDefault(), "Hum. %.1f %%", dato.getHumedad_pct()));
        holder.co2.setText(String.format(Locale.getDefault(), "CO₂ %.0f ppm", dato.getCo2_ppm_sim()));
        holder.uv.setText(String.format(Locale.getDefault(), "UV %.1f", dato.getUv_indice_sim()));
    }

    @Override
    public int getItemCount() { return lista.size(); }

    static class MainViewHolder extends RecyclerView.ViewHolder {
        TextView fecha, temperatura, humedad, co2, uv;

        MainViewHolder(@NonNull View itemView) {
            super(itemView);
            fecha = itemView.findViewById(R.id.itemFecha);
            temperatura = itemView.findViewById(R.id.itemTemperatura);
            humedad = itemView.findViewById(R.id.itemHumedad);
            co2 = itemView.findViewById(R.id.itemCo2);
            uv = itemView.findViewById(R.id.itemUv);
        }
    }
}
