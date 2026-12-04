package com.example.estacionambiental;

public class MainModel {

    private double temperatura_c;
    private double humedad_pct;
    private double co2_ppm_sim;
    private double uv_indice_sim;
    private long fecha;
    private String dispositivo;

    public MainModel() {
    }

    public double getTemperatura_c() {
        return temperatura_c;
    }

    public void setTemperatura_c(double temperatura_c) {
        this.temperatura_c = temperatura_c;
    }

    public double getHumedad_pct() {
        return humedad_pct;
    }

    public void setHumedad_pct(double humedad_pct) {
        this.humedad_pct = humedad_pct;
    }

    public double getCo2_ppm_sim() {
        return co2_ppm_sim;
    }

    public void setCo2_ppm_sim(double co2_ppm_sim) {
        this.co2_ppm_sim = co2_ppm_sim;
    }

    public double getUv_indice_sim() {
        return uv_indice_sim;
    }

    public void setUv_indice_sim(double uv_indice_sim) {
        this.uv_indice_sim = uv_indice_sim;
    }

    public long getFecha() {
        return fecha;
    }

    public void setFecha(long fecha) {
        this.fecha = fecha;
    }

    public String getDispositivo() {
        return dispositivo;
    }

    public void setDispositivo(String dispositivo) {
        this.dispositivo = dispositivo;
    }
}
