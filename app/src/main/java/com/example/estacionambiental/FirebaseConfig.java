package com.example.estacionambiental;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class FirebaseConfig {

    private static final String DATABASE_URL =
            "https://estacionambientalfinal-default-rtdb.firebaseio.com";

    private static final String RUTA_ESTACIONES = "estaciones";
    private static final String ID_ESTACION = "equipo01";

    public static DatabaseReference getStationReference() {

        return FirebaseDatabase
                .getInstance(DATABASE_URL)
                .getReference(RUTA_ESTACIONES)
                .child(ID_ESTACION);
    }

    public static DatabaseReference getCurrentReference() {

        return getStationReference().child("actual");
    }

    public static DatabaseReference getHistoryReference() {

        return getStationReference().child("historico");
    }
}