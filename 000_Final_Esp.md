# APP MÓVIL DE CLASIFICACIÓN DE PALABRAS - DOCUMENTACIÓN TÉCNICA

## 1. Propósito Central
La aplicación centraliza el aprendizaje de palabras en inglés para reducir la fricción causada por la información fragmentada (notas, diccionarios, etc.). Proporciona una plataforma única para importar, generar contexto, pronunciación y clasificar "palabras inglesas EngWords".

## 2. Descripción General del Software
* **Plataforma:** Móvil (Android 10+)
* **Sistema de Usuario:** Usuario único (sin roles complejos).
* **Enfoque:** Clasificación de palabras y práctica.
* **Backend:** **Google Cloud Database**.
* **Procesamiento:** **API para procesar "palabras inglesas EngWords"**.

## 3. Requisitos Funcionales

### 3.1. Gestión de Palabras y Clasificación
* **Registro de Palabras:** Importar nuevas listas de "palabras inglesas EngWords" a través de **ficheros CSV**.
* **Clasificación por Dificultad:** 
  1. ❌ (Cruz Roja) - Difícil / No conocida
  2. ❔ (Interrogante Amarillo) - En aprendizaje / Dudas
  3. ✅ (Check Verde) - Dominada / Conocida
* **Consulta y Búsqueda:** Buscar "palabras inglesas EngWords" en la base de datos personal. Filtrar por niveles de dificultad.

### 3.2. Proceso de Aprendizaje y Práctica
* **Modo de Clasificación Inicial:** Cuando se importa un nuevo CSV, el usuario ve cada palabra con los tres botones (❌ ❔ ✅) para asignar un nivel inicial.
* **Modo de Repaso:** 
  - **Modo 1:** Repasar palabras generales de la base de datos.
  - **Modo 2:** Repasar palabras pertenecientes específicamente a un nivel de dificultad seleccionado.

### 3.3. Interfaz de Usuario (UI/UX)
* **Progreso Visual:** Muestra el recuento total de "palabras inglesas EngWords" dentro de cada grupo de clasificación.

## 4. Arquitectura Técnica

### 4.1. Patrón y Tecnologías
* **Arquitectura:** MVVM (Model-View-ViewModel).
* **Lenguajes y Herramientas:** Kotlin, Android Studio.
* **Capa de Datos:** 
  - Local: Room (SQLite) para funcionalidad offline.
  - Remoto: **Google Cloud Database**.
  - Lógica: **API para el procesamiento de palabras**.

### 4.2. Estructura de Datos Generada
Cuando se sube un CSV, el sistema genera una tabla con 10 columnas:
1. Palabra en Inglés
2. Traducción al Español
3. Traducción al Francés
4. Traducción al Árabe
5. Frase de contexto 1 (Inglés)
6. Frase de contexto 2 (Inglés)
7. Frase de contexto 3 (Inglés)
8. Frase de contexto 4 (Inglés)
9. Pronunciación Fonética
10. Pronunciación en Audio

## 5. Discrepancias y Puntos a Revisar

> [!WARNING]
> Los siguientes puntos requieren aclaración o una decisión final:
> 1. **Relación del Modelo de Datos:** Aún no está claro si la relación entre Palabras y Dificultad debe ser de Muchos-a-Muchos o Uno-a-Muchos (específicamente en relación con palabras que pueden funcionar como diferentes tipos gramaticales, ej. "can" como verbo vs. sustantivo).
> 2. **Interactividad de la UI:** El umbral exacto para "pocos toques" en la interfaz de usuario está pendiente de especificación final.
