package com.example.estacionambiental;

import android.os.Bundle;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.FirebaseApp;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class HistoryActivity extends AppCompatActivity {

    private MainAdapter adapter;

    private TextView txtEstadoHistorial;

    private RecyclerView recycler;

    private DatabaseReference referenciaHistorial;

    private ValueEventListener listenerHistorial;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_history);

        txtEstadoHistorial = findViewById(R.id.txtEstadoHistorial);

        recycler = findViewById(R.id.recyclerHistorial);

        recycler.setLayoutManager(new LinearLayoutManager(this));

        adapter = new MainAdapter();

        recycler.setAdapter(adapter);

        findViewById(R.id.btnVolverHistorial)
                .setOnClickListener(v -> finish());

        referenciaHistorial = FirebaseConfig.getHistoryReference();
    }

    // Iniciar escucha cuando se abre la pantalla

    @Override
    protected void onStart() {
        super.onStart();

        escucharHistorial();
    }

    private void escucharHistorial() {

        if (FirebaseApp.getApps(this).isEmpty()) {
            txtEstadoHistorial.setText("Firebase sin configurar");
            return;
        }

        if (referenciaHistorial == null) {
            referenciaHistorial = FirebaseConfig.getHistoryReference();
        }

        txtEstadoHistorial.setText("Conectando con Firebase...");

        listenerHistorial = new ValueEventListener() {

            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {

                List<MainModel> lista = new ArrayList<>();

                // Obtener todos los registros históricos

                for (DataSnapshot registro : snapshot.getChildren()) {

                    MainModel item = registro.getValue(MainModel.class);

                    if (item != null) {
                        lista.add(item);
                    }
                }

                // Ordenar por fecha: más reciente primero

                lista.sort(
                        Comparator.comparingLong(MainModel::getFecha).reversed()
                );

                // Actualizar los elementos del adaptador

                adapter.setItems(lista);

                // Forzar actualización visual del RecyclerView

                adapter.notifyDataSetChanged();

                // Actualizar contador

                int cantidad = lista.size();

                if (cantidad == 0) {

                    txtEstadoHistorial.setText(
                            "No hay mediciones guardadas"
                    );

                } else {

                    txtEstadoHistorial.setText(
                            cantidad + " registros encontrados · En tiempo real"
                    );
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

                txtEstadoHistorial.setText(
                        "Error Firebase: " + error.getMessage()
                );

            }
        };

        // Escuchar cambios continuamente

        referenciaHistorial.addValueEventListener(listenerHistorial);
    }

    // Detener escucha cuando se cierra o abandona la pantalla

    @Override
    protected void onStop() {
        super.onStop();

        if (referenciaHistorial != null && listenerHistorial != null) {

            referenciaHistorial.removeEventListener(listenerHistorial);

            listenerHistorial = null;
        }
    }
}