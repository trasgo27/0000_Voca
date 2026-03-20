Resumen de la Solución Técnica
Tu aplicación necesita manejar tres capas principales:

Frontend (Móvil): Una interfaz en Android (Kotlin) para procesar los CSV y mostrar las listas.

Backend / API: Un servicio que actúe de puente entre tu app y los servicios de Google (Traducción, Gemini/Vertex AI para frases, y Text-to-Speech para el audio).

Persistencia: Google Firebase es la opción ideal aquí, ya que cubre tu requisito de "Google infrastructure" con una base de datos en tiempo real (Firestore) y almacenamiento de archivos (Storage para los .mp3).

Siguiente paso: Definición del Stack y Prototipado de Datos
El paso inmediato para pasar del papel al código es definir las herramientas exactas y crear un MVP (Producto Mínimo Viable) que procese una sola palabra.

1. Elección del Framework
Dado que mencionas "Android 10 o superior", tienes dos caminos principales:

Kotlin con Jetpack Compose: Si quieres un desarrollo nativo puro y el mejor rendimiento en Android.

No Flutter (Dart), ya que no quieres lanzar la misma app en iOS sin reescribir el código.

2. Configuración de Firebase (Tu infraestructura de Google)
Necesitarás configurar un proyecto en la consola de Firebase para habilitar:

Firestore: Para guardar el Data Model de la sección 11.

Firebase Auth: Para el requisito de seguridad de "autenticación opcional".

Cloud Functions: Para ejecutar la lógica de "Word Information Generation" (Sección 6) sin sobrecargar el teléfono del usuario.

| Fase | Tarea Principal | Objetivo Técnico |
| :--- | :--- | :--- |
| **Fase 1** | **Estructura Base** | Configurar el proyecto Android y la conexión con Firebase. |
| **Fase 2** | **Módulo CSV** | Crear la lógica de lectura de archivos y carga en la base de datos (evitando duplicados). |
| **Fase 3** | **Integración de IA** | Conectar con Google Cloud Translation y Text-to-Speech para enriquecer las palabras. |
| **Fase 4** | **UI & Filtros** | Implementar la lista de vocabulario con los 3 estados de clasificación (Red, Yellow, Green). |