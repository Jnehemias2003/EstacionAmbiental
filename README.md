# EstacionAmbiental

Proyecto Android Studio basado en la plantilla **Empty Views Activity**.

- Lenguaje: Java
- Interfaces: XML (Views)
- Gradle: Kotlin DSL
- Pantallas: inicio, mediciones ambientales e historial
- Base de datos: Firebase Realtime Database

## Abrir
En Android Studio selecciona **Open** y abre esta carpeta. Espera a que termine Gradle Sync.

## Ver las interfaces
En el panel izquierdo selecciona la vista **Android** y abre `app > res > layout`.
Abre `activity_main.xml`, `activity_dashboard.xml` y `activity_history.xml`. Selecciona **Design** o **Split** para ver cada interfaz.

## Firebase
Conecta desde **Tools > Firebase > Realtime Database**. Descarga el `google-services.json` del proyecto Firebase real y colócalo dentro de `app/` si el asistente no lo hace automáticamente. Revisa `FIREBASE_SETUP.md`.
