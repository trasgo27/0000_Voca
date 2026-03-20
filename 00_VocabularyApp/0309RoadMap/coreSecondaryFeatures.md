# Funcionalidades Principales (MVP)

Estos son los componentes esenciales requeridos para el lanzamiento del Producto Mínimo Viable según lo definido en el alcance del proyecto.

### Importación Masiva de Datos (CSV)

* 
**Nivel de Importancia:** 10/10 


* **Explicación:** Este es el punto de entrada principal de los datos. El sistema debe permitir a los usuarios subir archivos CSV de una sola columna con palabras en inglés, garantizando la eliminación automática de duplicados frente a la base de datos local existente.



### Generación Automática de Contenido

* 
**Nivel de Importancia:** 10/10 


* 
**Explicación:** Tras la importación, la aplicación debe obtener automáticamente datos lingüísticos a través de APIs, incluyendo traducciones al español, francés y árabe; tres frases de ejemplo; transcripciones fonéticas; y archivos de audio MP3 para la pronunciación.



### Almacenamiento Local/Offline

* 
**Nivel de Importancia:** 9/10 


* 
**Explicación:** Para garantizar una funcionalidad 100% offline tras la obtención inicial de datos, todos los metadatos y archivos de audio generados deben almacenarse localmente utilizando una arquitectura Room/SQLite.



### Clasificación Básica y Modo de Estudio

* 
**Nivel de Importancia:** 9/10 


* 
**Explicación:** Los usuarios deben poder clasificar las palabras en tres categorías (Difícil ❌, Intermedio ❔ y Fácil ✅) a través de una interfaz dedicada que permita el filtrado y la revisión aleatoria de palabras.



---

# Funcionalidades Secundarias (Versiones Futuras)

Estas características representan la evolución del producto a largo plazo y no son estrictamente necesarias para el lanzamiento inicial.

### Sincronización en la Nube

* 
**Nivel de Importancia:** 6/10 


* 
**Explicación:** Aunque el alcance actual establece explícitamente que no hay sincronización entre dispositivos, añadir un backend en la nube en el futuro permitiría a los usuarios acceder a su base de datos de más de 50,000 palabras desde cualquier dispositivo.



### Autenticación de Usuarios y Perfiles

* 
**Nivel de Importancia:** 5/10 


* 
**Explicación:** Aunque actualmente se considera opcional, un sistema de inicio de sesión sería necesario para dar soporte al almacenamiento en la nube y a las estadísticas de aprendizaje personalizadas en diferentes plataformas.



### Uso Compartido Social y Colaboración

* **Nivel de Importancia:** 4/10
* 
**Explicación:** Esto permitiría a los estudiantes compartir listas de palabras personalizadas o informes de progreso con sus compañeros, aunque no forma parte de la experiencia central de aprendizaje individual "offline-first".



### Gamificación Avanzada

* **Nivel de Importancia:** 3/10
* 
**Explicación:** Futuras iteraciones podrían incluir puntos de experiencia (XP), rachas diarias o tablas de clasificación competitivas para aumentar la retención del usuario más allá del "Modo Test" básico y el panel de estadísticas.