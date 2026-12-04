plugins {
    id("com.android.application")
    id("com.google.gms.google-services")
    // Tools > Firebase puede agregar el plugin Google Services al conectar tu proyecto.
}

android {
    namespace = "com.example.estacionambiental"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.estacionambiental"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("androidx.cardview:cardview:1.0.0")
    implementation("androidx.recyclerview:recyclerview:1.3.2")

    implementation(platform("com.google.firebase:firebase-bom:33.7.0"))

    implementation("com.google.firebase:firebase-database")
    implementation("com.google.firebase:firebase-auth")
}
