# Firebase Realtime Database

La aplicación consulta la ruta `estaciones/equipo01`.

```text
estaciones
  equipo01
    actual
      temperatura_c
      humedad_pct
      co2_ppm_sim
      uv_indice_sim
      fecha
      dispositivo
    historico
      registro_1
      registro_2
```

Conecta desde Android Studio: Tools > Firebase > Realtime Database > Connect to Firebase > Add the Realtime Database SDK.

Descarga el `google-services.json` del proyecto Firebase real y colócalo dentro de `app/`. Si el asistente lo indica, aplica el plugin Google Services en `app/build.gradle.kts`.

Las claves de Firebase deben coincidir con las propiedades de `MainModel.java`. Los datos reales aparecerán cuando Wokwi/ESP32 escriba en esa ruta.
