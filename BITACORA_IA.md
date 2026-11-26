# Bitácora de uso de IA — Patrón Mediator

Aprendiz: Yoalmi Guadalupe Betancourt Rivera  
Ficha: 3409871  
Fecha de inicio: 22/11/2026

La bitácora registra el proceso de análisis, identificación y corrección de errores del patrón Mediator, incluyendo el uso de 
herramientas de inteligencia artificial como apoyo al desarrollo.


## 1. Predicción sin IA (máx. 20 minutos)
Antes de consultar herramientas de inteligencia artificial, se revisaron el README y el código fuente para 
identificar posibles errores.

# Error 1. CentralPedidos.java
- ¿Qué creo que está mal? El evento `PEDIDO_LISTO` enviaba nuevamente el pedido a Cocina.
- ¿Qué regla de negocio rompe? Cuando un pedido está listo, debe enviarse a Despacho.

# Error 2. CentralPedidos.java
- ¿Qué creo que está mal? Los eventos desconocidos se ignoraban sin generar ningún error.
- ¿Qué regla de negocio rompe? Los eventos desconocidos deben lanzar `IllegalArgumentException`.

# Error 3. Despacho.java
- ¿Qué creo que está mal? Al quedar libre un repartidor, no se asignaba el pedido pendiente más antiguo.
- ¿Qué regla de negocio rompe? Debe asignarse inmediatamente el pedido pendiente más antiguo.

---

## 2. Registro de interacciones con IA

Se consultaron diferentes herramientas para analizar los errores encontrados y recibir orientación sobre las pruebas y posibles correcciones.

### Interacción 1. ChatGPT
- Prompt (resumen): Analizar los errores de enrutamiento de `PEDIDO_LISTO`, eventos desconocidos y asignación de pedidos pendientes.
- ¿Qué respondió? Identificó los tres problemas, explicó las reglas incumplidas y orientó la creación de pruebas y correcciones.
- ¿Era correcto? ¿Cómo lo verifiqué? Se revisó el código y se ejecutaron las pruebas JUnit 5 para comprobar los comportamientos.
- ¿Lo usé? Sí.

### Interacción 2. Gemini
- Prompt (resumen): Analizar los tres errores, explicar las reglas afectadas y proponer pruebas JUnit 5.
- ¿Qué respondió? Identificó los errores, explicó sus impactos y propuso pruebas con verificaciones de interacciones y revisión de la arquitectura.
- ¿Era correcto? ¿Cómo lo verifiqué? Se compararon sus propuestas con las clases y pruebas reales del proyecto. 
- Algunas verificaciones con mocks no correspondían directamente a la implementación utilizada.
- ¿Lo usé? Modificado.

### Interacción 3. Duck.ai
- Prompt (resumen): Analizar los mismos errores y explicar qué deberían comprobar las pruebas antes de corregir el código.
- ¿Qué respondió? Identificó los tres incumplimientos y recomendó revisar el contrato de eventos, el orden de la cola, los casos límite y la concurrencia.
- ¿Era correcto? ¿Cómo lo verifiqué? Su análisis coincidió con las reglas del README. Se contrastó con las pruebas ejecutadas en el proyecto.
- ¿Lo usé? Sí.

---

## 3. Jurado de IAs

Se envió la misma consulta a tres herramientas diferentes para comparar sus respuestas sobre los errores del patrón Mediator.

- Pregunta enviada: Analizar los tres errores del patrón Mediator, relacionarlos con las reglas de negocio y proponer pruebas 
- JUnit 5 y aspectos a revisar antes de corregirlos.

# ChatGPT
Identificó los tres errores y orientó las pruebas y correcciones.

# Gemini
Identificó los tres errores y presentó un análisis más detallado, incluyendo verificaciones con mocks.

# Duck.ai
Identificó los tres errores y propuso pruebas de comportamiento y revisión de casos límite.

# ¿Quién acertó? ¿En qué discreparon?
Las tres herramientas identificaron correctamente los incumplimientos. Gemini profundizó en el uso de mocks, 
mientras Duck.ai fue más prudente al no tener acceso al código fuente. Las pruebas reales del proyecto permitieron 
verificar los resultados.

---

## 4. Errores encontrados y corregidos

## Error 1. Enrutamiento incorrecto de PEDIDO_LISTO

- Error: `PEDIDO_LISTO` enviaba nuevamente el pedido a Cocina en lugar de enviarlo a Despacho.
- Prueba que lo demuestra: `pedidoListoVaADespacho()`.
- Commit de la corrección: `a936466`.
- ¿Lo encontré yo, la IA o ambos? Ambos.

## Error 2. Eventos desconocidos ignorados

- Error: Los eventos desconocidos se ignoraban en lugar de lanzar una excepción.
- Prueba que lo demuestra: `eventoDesconocidoLanzaExcepcion()`.
- Commit de la corrección: `a936466`.
- ¿Lo encontré yo, la IA o ambos? Ambos.

## Error 3. Falta de asignación de pedidos pendientes
- Error: Al quedar libre un repartidor, no se asignaba el pedido pendiente más antiguo.
- Prueba que lo demuestra:`repartidorLibreRecibePedidoMasAntiguo()`.
- Commit de la corrección: `a936466`.
- ¿Lo encontré yo, la IA o ambos? Ambos.

Resultado de las pruebas:después de realizar las correcciones, se ejecutaron las seis pruebas del proyecto y todas finalizaron correctamente: 6 pruebas exitosas y 0 fallidas.

---

## 5. Lo que la IA hizo mal o no vio
Durante la revisión del caso de asignación de pedidos pendientes, la IA propuso inicialmente una expectativa incorrecta para el resultado de la prueba. 
Al revisar nuevamente el orden de los pedidos y el funcionamiento de la cola, se identificó que, después de entregar el pedido P1, el pedido P2 debía 
quedar asignado al repartidor disponible y P3 debía continuar pendiente.

Por esta razón, se ajustó la prueba para que verificara el comportamiento esperado. Esto permitió comprobar que las sugerencias de la IA deben revisarse
y contrastarse con las reglas de negocio antes de utilizarlas.

---

## 6. Reflexión final
La inteligencia artificial ayudó a identificar los errores y comprender qué reglas de negocio estaban siendo incumplidas. 
También facilitó la elaboración de pruebas y la revisión de las posibles soluciones. Sin embargo, fue necesario revisar 
las propuestas y comprobarlas directamente en el código, porque algunas sugerencias no coincidían con la implementación 
del proyecto. Aprendí que el patrón Mediator permite centralizar la comunicación entre los componentes sin que dependan 
directamente unos de otros. También comprendí la importancia de respetar el orden de los pedidos pendientes y validar los 
eventos recibidos. Finalmente, comprobé que las pruebas permiten verificar que las correcciones realmente solucionan los
problemas.

---
## 7. Refactorización y pruebas finales

Después de corregir los errores, se realizó una refactorización en la clase Despacho.

- Cambio realizado: Se creó el método privado asignarSiguientePedido() para separar la lógica de asignación 
del siguiente pedido pendiente y mejorar la organización del código.
- Verificación: Se ejecutó el comando mvn test.
- Resultado: Las 6 pruebas se ejecutaron correctamente, sin fallos ni errores.
- Commit de refactorización: d9c4ca1 — refactor: mejora legibilidad de despacho.