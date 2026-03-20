# Funcionalidades Principales (MVP)

Estas son las funcionalidades esenciales requeridas para el lanzamiento inicial con el fin de entregar el valor principal de la aplicación según el alcance técnico.

### Importación Masiva de Datos por CSV

* **Nivel de Importancia:** 10/10
* **Explicación:** La piedra angular de la aplicación. Permite a los usuarios alimentar el sistema con listas de palabras en inglés de una sola columna. Debe incluir la lógica para descartar duplicados y fusionar nuevas entradas con la base de datos local existente.

### Generación Automática de Contenido Multilingüe

* **Nivel de Importancia:** 10/10
* **Explicación:** El principal diferenciador de la app. Para cada palabra, el sistema debe utilizar APIs externas para generar traducciones (español, francés, árabe), tres frases de ejemplo únicas, transcripciones fonéticas escritas y archivos de audio de pronunciación.

### Sistema de Clasificación de 3 Niveles (❌, ❔, ✅)

* **Nivel de Importancia:** 9/10
* **Explicación:** El modelo de interacción principal para el usuario. Permite el etiquetado inmediato de las palabras en "No aprendida", "Incierta" o "Dominada" con un solo toque en el icono correspondiente.

### Navegación y Filtrado por Categorías

* **Nivel de Importancia:** 9/10
* **Explicación:** Una utilidad fundamental que permite a los usuarios segmentar su base de datos de más de 50,000 palabras. Los usuarios pueden seleccionar un icono específico del menú para estudiar solo las palabras dentro de ese nivel de dificultad.

### Persistencia Local y Soporte Offline

* **Nivel de Importancia:** 8/10
* **Explicación:** Esencial para una herramienta de aprendizaje. Una vez que el contenido se genera a través de la API, todos los datos de texto y audio deben almacenarse en el dispositivo para que el usuario pueda estudiar en cualquier lugar sin conexión a Internet.

---

# Funcionalidades Secundarias (Versiones Futuras)

Estas características mejoran la experiencia del usuario y la escalabilidad a largo plazo, pero no son necesarias para el lanzamiento funcional inicial.

### Sincronización en la Nube

* **Nivel de Importancia:** 6/10
* **Explicación:** Permite a los usuarios mantener su base de datos de palabras en múltiples dispositivos Android. Requeriría una infraestructura de backend que actualmente está fuera del alcance del MVP.

### Autenticación y Perfiles de Usuario

* **Nivel de Importancia:** 5/10
* **Explicación:** Necesario para asegurar los datos del usuario en la nube y ofrecer informes de aprendizaje personalizados. Actúa como puerta de entrada para cualquier futura función social o de suscripción.

### Intercambio Social y Colaboración

* **Nivel de Importancia:** 4/10
* **Explicación:** Permite a los estudiantes compartir listas de palabras específicas o logros con otros. Aunque es beneficioso para el crecimiento, es secundario al proceso de aprendizaje individual.

### Gamificación Avanzada

* **Nivel de Importancia:** 3/10
* **Explicación:** Implementación de rachas, puntos o insignias para aumentar la retención a largo plazo. Se construye sobre el "Modo Test" existente, pero no es crítico para la utilidad de la aplicación.