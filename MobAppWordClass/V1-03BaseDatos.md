Excelente elección. La **Fase 1** es los cimientos de tu edificio. Si la configuración inicial es sólida, el resto del desarrollo será mucho más fluido.

Aquí tienes el desglose técnico paso a paso para configurar un proyecto moderno de Android (usando Kotlin y Jetpack Compose) conectado a Firebase.

---

## Detalle de la Fase 1: Estructura Base

### 1. Configuración del Entorno de Desarrollo

* **Instalar Android Studio:** Descargar la última versión estable (Ladybug o superior).
* **Crear el Proyecto:** Seleccionar la plantilla **"Empty Compose Activity"**.
* **Language:** Kotlin.
* **Minimum SDK:** API 29 (Android 10.0), cumpliendo con tu requisito no funcional.
* **Build Configuration:** Usar `Kotlin DSL (build.gradle.kts)` para una gestión de dependencias moderna.



### 2. Registro en la Consola de Firebase

* Ir a [Firebase Console](https://console.firebase.google.com/).
* **Crear un Proyecto:** Dale un nombre (ej. "AI-Vocab-Learner").
* **Registrar la App de Android:** Necesitarás el **Package Name** de tu proyecto (ej. `com.tuusuario.aivocab`).
* **Certificado SHA-1:** Generar la huella digital de firma (obligatorio para Google Auth y ciertas funciones de Firebase).

### 3. Integración del Archivo de Configuración

* Descargar el archivo `google-services.json` proporcionado por Firebase.
* Colocarlo en la carpeta `/app` de tu proyecto Android. Este archivo contiene las credenciales de API para que tu app "hable" con la infraestructura de Google.

### 4. Configuración de Dependencias (Gradle)

Debes añadir los SDKs de Firebase al archivo `build.gradle.kts (Module :app)`. Para tu proyecto, los esenciales son:

```kotlin
dependencies {
    // Importa el BoM (Bill of Materials) para gestionar versiones automáticamente
    implementation(platform("com.google.firebase:firebase-bom:32.7.0"))

    // Dependencias específicas para tu SRS
    implementation("com.google.firebase:firebase-analytics-ktx") // Analíticas
    implementation("com.google.firebase:firebase-firestore-ktx") // Base de datos (Requisito 9)
    implementation("com.google.firebase:firebase-auth-ktx")      // Seguridad (Requisito 13)
    implementation("com.google.firebase:firebase-storage-ktx")   // Audio mp3 (Requisito 6)
}

```

### 5. Inicialización de Firebase en el Código

En tu clase `MainActivity.kt` o en una clase `Application` personalizada, debes verificar que Firebase se inicie al arrancar la app:

```kotlin
class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        FirebaseApp.initializeApp(this)
    }
}

```

---

### Arquitectura de Conexión

Para que visualices cómo fluye la información en esta fase:

### Resumen de Herramientas en esta fase:

* **IDE:** Android Studio.
* **Lenguaje:** Kotlin.
* **UI:** Jetpack Compose (Declarativa).
* **Backend:** Firebase Console.

---

**¿Te gustaría que te proporcione el código exacto para los archivos `build.gradle.kts` o prefieres que pasemos a diseñar la estructura de carpetas (MVVM) de la App?**