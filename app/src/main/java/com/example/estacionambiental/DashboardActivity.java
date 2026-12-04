package com.example.estacionambiental;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.FirebaseApp;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.ValueEventListener;
import java.util.Locale;

public class DashboardActivity extends AppCompatActivity {
    private TemperatureGaugeView gaugeTemperatura;
    private HumidityChartView graficoHumedad;
    private TextView txtHumedad, txtCo2, txtUv, txtEstado;
    private DatabaseReference referenciaActual;
    private ValueEventListener listenerActual;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        gaugeTemperatura = findViewById(R.id.gaugeTemperatura);
        graficoHumedad = findViewById(R.id.graficoHumedad);
        txtHumedad = findViewById(R.id.txtHumedad);
        txtCo2 = findViewById(R.id.txtCo2);
        txtUv = findViewById(R.id.txtUv);
        txtEstado = findViewById(R.id.txtEstado);

        Button btnHistorial = findViewById(R.id.btnHistorial);
        btnHistorial.setOnClickListener(v ->
                startActivity(new Intent(this, HistoryActivity.class)));

        findViewById(R.id.btnVolver).setOnClickListener(v -> finish());
        escucharFirebase();
    }

    private void escucharFirebase() {
        if (FirebaseApp.getApps(this).isEmpty()) {
            txtEstado.setText("Firebase sin configurar");
            return;
        }

        referenciaActual = FirebaseConfig.getCurrentReference();
        listenerActual = new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                MainModel dato = snapshot.getValue(MainModel.class);
                if (dato == null) {
                    txtEstado.setText("Conectado · esperando datos");
                    return;
                }
                gaugeTemperatura.setTemperature((float) dato.getTemperatura_c());
                txtHumedad.setText(String.format(Locale.getDefault(), "%.1f %%", dato.getHumedad_pct()));
                txtCo2.setText(String.format(Locale.getDefault(), "%.0f ppm", dato.getCo2_ppm_sim()));
                txtUv.setText(String.format(Locale.getDefault(), "%.1f", dato.getUv_indice_sim()));
                graficoHumedad.addValue((float) dato.getHumedad_pct());
                txtEstado.setText("● Conectado en tiempo real");
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                txtEstado.setText("Error: " + error.getMessage());
            }
        };
        referenciaActual.addValueEventListener(listenerActual);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (referenciaActual != null && listenerActual != null) {
            referenciaActual.removeEventListener(listenerActual);
        }
    }
}
