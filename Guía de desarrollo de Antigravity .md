# **Paso a paso para desarrollar la app con Antigravity**

## **Fase 1\. Definir el proyecto base**

### **Paso 1: pedir la especificación técnica inicial**

Primero haz que Antigravity transforme tu idea en una especificación técnica clara.

**Prompt para Antigravity:**

```
Quiero que actúes como arquitecto de software mobile senior.

Necesito definir la especificación técnica de una aplicación móvil Android para aprender vocabulario en inglés.

Contexto funcional:
- El usuario sube archivos CSV con palabras en inglés.
- Cada fila contiene una palabra.
- La app importa esas palabras a una base de datos personal.
- Para cada palabra, el sistema genera:
  - traducción al español
  - traducción al francés
  - traducción al árabe
  - 3 frases de ejemplo en inglés
  - transcripcion fonética
  - pronunciación en audio
- El usuario puede clasificar cada palabra con 3 estados:
  - ❌ no la conoce
  - ❔ la está aprendiendo
  - ✅ la conoce
- El usuario puede filtrar palabras por esos estados.
- El usuario puede subir nuevos CSV en cualquier momento y las nuevas palabras se añaden sin borrar las anteriores.

Quiero que generes una especificación técnica completa del MVP, incluyendo:
1. objetivos del producto
2. alcance del MVP
3. requisitos funcionales
4. requisitos no funcionales
5. flujo principal de usuario
6. riesgos técnicos
7. decisiones técnicas recomendadas

Devuélvelo de forma estructurada y clara.
```

---

## **Fase 2\. Elegir la tecnología**

### **Paso 2: pedir el stack recomendado**

Antes de generar código, pídele que elija una arquitectura concreta.

**Prompt:**

```
Ahora quiero que me propongas el stack tecnológico ideal para esta app móvil Android.

Objetivo:
- app sencilla
- escalable
- rápida de desarrollar
- buena UX
- almacenamiento local
- posibilidad de integrar APIs para traducción, frases y pronunciación

Quiero que decidas y justifiques:
1. framework móvil
2. lenguaje
3. arquitectura recomendada
4. base de datos local
5. librería para importar CSV
6. librería para audio o text-to-speech
7. estrategia de consumo de APIs
8. estructura de carpetas del proyecto

Además, elige una única opción final recomendada para construir el MVP.
```

---

## **Fase 3\. Diseñar la arquitectura**

### **Paso 3: pedir la arquitectura de software**

Con el stack decidido, haces que te diseñe la estructura interna.

**Prompt:**

```
Con base en el stack elegido, diseña la arquitectura completa del software para esta app.

Quiero que definas:
1. capas del sistema
2. separación entre UI, lógica de negocio y datos
3. módulos principales
4. flujo de importación CSV
5. flujo de enriquecimiento automático de palabras
6. flujo de clasificación de palabras
7. flujo de filtros
8. manejo de errores
9. estrategia para escalabilidad futura

Incluye también:
- diagrama lógico explicado en texto
- estructura de carpetas
- responsabilidades de cada módulo
```

---

## **Fase 4\. Diseñar la base de datos**

### **Paso 4: pedir el modelo de datos**

Aquí defines exactamente qué se guarda.

**Prompt:**

```
Diseña el modelo de datos de la aplicación.

Necesito una entidad principal para almacenar palabras importadas desde CSV.

Cada palabra debe poder guardar:
- palabra en inglés
- traducción al español
- traducción al francés
- traducción al árabe
- 4 frases en inglés
- pronunciación escrita
- audio de pronunciación
- estado de aprendizaje: unknown / learning / known
- fecha de creación
- origen del archivo CSV
- campos técnicos necesarios

Quiero que definas:
1. modelo de entidad
2. tipos de datos
3. reglas de validación
4. claves únicas
5. estrategia para evitar duplicados
6. diseño de la base de datos local
7. posibles migraciones futuras

Devuélvelo como modelo técnico listo para implementar.
```

---

## **Fase 5\. Definir el flujo funcional completo**

### **Paso 5: pedir los casos de uso**

Esto ayuda mucho a que luego el código salga mejor.

**Prompt:**

```
Quiero que definas los casos de uso del sistema para esta app.

Incluye como mínimo:
1. importar CSV
2. validar archivo CSV
3. guardar palabras
4. enriquecer automáticamente cada palabra
5. listar palabras
6. ver detalle de una palabra
7. clasificar palabra con ❌ ❔ ✅
8. cambiar clasificación
9. filtrar por estado
10. reproducir audio
11. manejar errores de importación o API

Para cada caso de uso, describe:
- objetivo
- actor
- precondiciones
- flujo principal
- flujos alternativos
- resultado esperado
```

---

# **Desarrollo del software en Antigravity**

## **Fase 6\. Crear el proyecto base**

### **Paso 6: pedir la generación del proyecto inicial**

Ahora sí, que empiece a escribir código.

**Prompt:**

```
Genera la base del proyecto completo para esta aplicación móvil Android usando el stack elegido anteriormente.

Quiero que crees:
1. estructura de carpetas
2. configuración inicial del proyecto
3. dependencias principales
4. navegación base
5. tema visual inicial
6. configuración de base de datos local
7. pantallas vacías iniciales

Pantallas mínimas:
- Home
- Import CSV
- Lista de palabras
- Detalle de palabra
- Filtros
- Ajustes

Devuélveme el código del proyecto base por archivos, bien organizado.
```

---

## **Fase 7\. Implementar la base de datos**

### **Paso 7: pedir la capa de persistencia**

Primero la base local.

**Prompt:**

```
Implementa la capa de persistencia local de la app.

Necesito:
1. modelo de datos de palabras
2. tabla o colección local
3. repositorio de acceso a datos
4. operaciones CRUD básicas
5. consulta para filtrar por estado
6. lógica para insertar sin duplicar palabras
7. soporte para actualizar el estado de aprendizaje

Devuélveme el código completo por archivos y explica cómo se conecta con el resto de la app.
```

---

## **Fase 8\. Implementar la importación CSV**

### **Paso 8: pedir el módulo de importación**

Aquí entra el primer caso real de negocio.

**Prompt:**

```
Implementa el módulo de importación de archivos CSV para la app.

Requisitos:
- el usuario selecciona un archivo CSV
- el archivo contiene una columna llamada word
- cada fila representa una palabra en inglés
- hay que leer el CSV
- validar el formato
- ignorar filas vacías
- normalizar espacios
- insertar las nuevas palabras en la base de datos
- no duplicar palabras ya existentes
- guardar trazabilidad del archivo importado si es posible

Quiero:
1. servicio de importación
2. parser CSV
3. validaciones
4. manejo de errores
5. integración con la pantalla de importación
6. feedback visual al usuario

Devuélveme el código completo por archivos.
```

---

## **Fase 9\. Implementar el enriquecimiento automático**

### **Paso 9: pedir el servicio que completa la información**

Este es uno de los bloques más importantes.

**Prompt:**

```
Implementa el módulo de enriquecimiento automático de palabras.

Para cada palabra en inglés, el sistema debe obtener o generar:
- traducción al español
- traducción al francés
- traducción al árabe
- 4 frases de ejemplo en inglés
- pronunciación escrita
- audio de pronunciación

Necesito que propongas la mejor estrategia técnica para el MVP:
- uso de APIs externas
- uso de TTS del dispositivo cuando convenga
- sistema de reintentos
- control de errores
- control de coste
- almacenamiento en caché de resultados

Luego implementa:
1. interfaz del servicio
2. lógica del enriquecimiento
3. actualización de la base de datos
4. estados loading / success / error
5. procesamiento por lotes si hace falta

Devuélveme el código completo y explica las decisiones.
```

---

## **Fase 10\. Implementar la lista de palabras**

### **Paso 10: pedir la pantalla principal operativa**

Ahora ya puedes ver valor en la app.

**Prompt:**

```
Implementa la pantalla de listado de palabras.

Cada item debe mostrar:
- palabra en inglés
- traducción al español
- estado de aprendizaje
- acceso rápido al detalle
- botones de clasificación: ❌ ❔ ✅

La pantalla debe incluir:
1. listado paginado o eficiente para muchas palabras
2. diseño limpio y móvil
3. actualización inmediata al cambiar clasificación
4. estado vacío si no hay palabras
5. estado loading
6. integración con la base de datos local

Devuélveme el código completo por archivos.
```

---

## **Fase 11\. Implementar la clasificación**

### **Paso 11: pedir la lógica de los 3 botones**

Esto debe quedar muy sólido.

**Prompt:**

```
Implementa la lógica de clasificación de palabras.

Cada palabra debe poder marcarse como:
- unknown = ❌
- learning = ❔
- known = ✅

Quiero:
1. componente reutilizable para los 3 botones
2. actualización instantánea del estado
3. persistencia en base de datos
4. cambio visual del botón seleccionado
5. posibilidad de reclasificar una palabra en cualquier momento

Devuélveme el código del componente, la lógica y la integración con la lista y el detalle.
```

---

## **Fase 12\. Implementar filtros**

### **Paso 12: pedir el filtrado de palabras**

Ya con esto tienes la funcionalidad central.

**Prompt:**

```
Implementa el sistema de filtros por estado de aprendizaje.

El usuario debe poder ver:
- solo palabras con ❌
- solo palabras con ❔
- solo palabras con ✅
- todas las palabras

Necesito:
1. componente de filtros
2. integración en la pantalla de lista
3. consultas eficientes a base de datos
4. actualización reactiva del listado
5. diseño UX simple y claro

Devuélveme el código completo por archivos.
```

---

## **Fase 13\. Pantalla de detalle de palabra**

### **Paso 13: pedir la ficha completa de cada palabra**

Aquí enseñas todo el contenido enriquecido.

**Prompt:**

```
Implementa la pantalla de detalle de palabra.

Debe mostrar:
- palabra en inglés
- traducción al español
- traducción al francés
- traducción al árabe
- 4 frases en inglés
- pronunciación escrita
- botón para reproducir audio
- clasificación actual con opción de cambiarla

Añade:
1. diseño claro y legible
2. buena jerarquía visual
3. integración con base de datos
4. manejo de campos vacíos o pendientes de generar

Devuélveme el código completo por archivos.
```

---

## **Fase 14\. Audio y pronunciación**

### **Paso 14: pedir la reproducción de audio**

Aquí defines si va con archivo o con TTS.

**Prompt:**

```
Implementa la funcionalidad de pronunciación en audio para cada palabra.

Objetivo:
- que el usuario pueda pulsar un botón y escuchar la pronunciación

Quiero que el MVP priorice la solución más simple y robusta.

Evalúa e implementa una de estas opciones:
1. usar TTS nativo del dispositivo
2. guardar audios generados externamente
3. solución híbrida

Incluye:
- componente de reproducción
- manejo de errores
- UX del botón de audio
- integración con la pantalla de detalle y/o lista
```

---

# **Mejoras de producto**

## **Fase 15\. Diseño visual profesional**

### **Paso 15: pedir mejora UI/UX**

Después de tener la app funcional, mejora el aspecto.

**Prompt:**

```
Ahora quiero mejorar el diseño UI/UX de toda la app para que tenga aspecto profesional, moderno y limpio.

Objetivos:
- interfaz móvil minimalista
- muy fácil de usar
- colores claros para aprendizaje
- buena legibilidad
- buena jerarquía visual
- botones de clasificación muy intuitivos

Rediseña:
- Home
- Import CSV
- Lista de palabras
- Detalle de palabra
- Filtros
- estados vacíos y loading

Devuélveme el código actualizado por archivos y explica los cambios de diseño.
```

---

## **Fase 16\. Búsqueda y ordenación**

### **Paso 16: añadir funciones útiles**

Esto ya es mejora del MVP.

**Prompt:**

```
Añade funcionalidades extra a la lista de palabras:

1. buscador por palabra en inglés
2. orden alfabético
3. orden por fecha de importación
4. orden por estado de aprendizaje

Quiero:
- UX simple
- consultas eficientes
- integración con filtros existentes
- código limpio y mantenible
```

---

## **Fase 17\. Estadísticas de progreso**

### **Paso 17: añadir visión de avance**

Muy útil para engagement.

**Prompt:**

```
Implementa una pantalla de estadísticas de progreso.

Debe mostrar:
- número total de palabras
- cuántas están en ❌
- cuántas están en ❔
- cuántas están en ✅
- porcentaje de progreso

Quiero:
1. consultas a base de datos
2. UI visual simple
3. tarjetas o gráficos sencillos
4. integración con navegación principal
```

---

# **Calidad y despliegue**

## **Fase 18\. Testing**

### **Paso 18: pedir pruebas automáticas**

Muy importante antes de cerrar.

**Prompt:**

```
Genera una estrategia de testing para esta app e implementa los tests más importantes.

Incluye:
1. tests del parser CSV
2. tests de validación
3. tests de inserción sin duplicados
4. tests de clasificación
5. tests de filtros
6. tests del repositorio de datos
7. tests de componentes críticos

Devuélveme los archivos de test y cómo ejecutarlos.
```

---

## **Fase 19\. Manejo de errores y robustez**

### **Paso 19: endurecer la app**

Pídele que revise los fallos típicos.

**Prompt:**

```
Haz una revisión de robustez del proyecto y mejora el manejo de errores.

Quiero que identifiques y soluciones:
- errores de importación CSV
- errores de datos vacíos
- duplicados
- fallos de audio
- fallos de APIs externas
- estados de carga bloqueados
- problemas de navegación
- edge cases de UI

Devuélveme:
1. lista de problemas detectados
2. mejoras propuestas
3. código corregido
```

---

## **Fase 20\. Generar build final Android**

### **Paso 20: pedir preparación para entrega**

Último bloque.

**Prompt:**

```
Prepara el proyecto para generar la versión final Android.

Necesito:
1. revisión de configuración de producción
2. optimización básica
3. limpieza de código
4. variables de entorno
5. instrucciones para compilar APK o AAB
6. checklist final de publicación

Devuélveme los pasos exactos para generar la build final.
```

---

# **Orden correcto recomendado**

Este sería el orden ideal real:

1. Especificación técnica  
2. Stack tecnológico  
3. Arquitectura  
4. Modelo de datos  
5. Casos de uso  
6. Proyecto base  
7. Base de datos  
8. Importación CSV  
9. Enriquecimiento automático  
10. Lista de palabras  
11. Clasificación  
12. Filtros  
13. Detalle de palabra  
14. Audio  
15. UI/UX  
16. Búsqueda y ordenación  
17. Estadísticas  
18. Testing  
19. Robustez  
20. Build final

---

# **Consejo importante para usar Antigravity bien**

La mejor forma de trabajar con él es esta:

**Regla 1:** un prompt \= un bloque funcional  
**Regla 2:** no pedir 20 cosas a la vez  
**Regla 3:** cuando te genere código, el siguiente prompt debe empezar con:

```
Usa como base el código y la arquitectura ya generados. No reescribas todo el proyecto. Solo añade o modifica lo necesario para implementar este siguiente bloque:
```

Ese prefijo ayuda muchísimo a que no destruya lo anterior.

---

# **Plantilla universal para cada nuevo paso**

Puedes reutilizar esta plantilla siempre:

```
Usa como base el código y la arquitectura ya generados. No reescribas todo el proyecto. Solo añade o modifica lo necesario para implementar este bloque.

Bloque a desarrollar:
[ESCRIBIR AQUÍ EL BLOQUE]

Objetivo funcional:
[ESCRIBIR AQUÍ EL OBJETIVO]

Requisitos:
[LISTA DE REQUISITOS]

Quiero que me devuelvas:
1. explicación técnica breve
2. archivos nuevos o modificados
3. código completo por archivo
4. instrucciones de integración
5. posibles riesgos o mejoras
```

---

# **Recomendación práctica**

Empieza ahora mismo con estos 5 prompts, en este orden:

1. especificación técnica  
2. stack tecnológico  
3. arquitectura  
4. modelo de datos  
5. proyecto base

Cuando tengas eso, ya entras a implementación real.

Puedo prepararte ahora el **pack completo de prompts 1 a 20 ya redactados y listos para copiar/pegar en Antigravity**.

