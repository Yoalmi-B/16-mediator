# MercaSENA · Patrón Mediator (Comportamiento)

**Dominio:** Coordinación de cocina, despacho y atención al cliente

## Contexto

MercaSENA también vende comida preparada. Tres áreas deben coordinarse: **atención al cliente** recibe el pedido, **cocina** lo prepara y **despacho** asigna un repartidor. Si cada área llamara directamente a las otras, el sistema se volvería una telaraña de dependencias. Con **Mediator**, las áreas solo hablan con una `CentralPedidos`, que decide qué hacer con cada evento.

Clases principales:

- `Mediador`: interfaz.
- `CentralPedidos`: mediador concreto.
- `AtencionCliente`, `Cocina` y `Despacho`: componentes que **solo** conocen al mediador.

## Reglas de negocio

1. **Flujo de eventos:**
   - `PEDIDO_CREADO`: la cocina empieza a preparar el pedido.
   - `PEDIDO_LISTO`: despacho asigna un repartidor.
   - `PEDIDO_ENTREGADO`: atención al cliente envía la encuesta de satisfacción.
2. Si no hay repartidores libres, el pedido queda en **cola de pendientes**. Cuando un repartidor entrega un pedido y queda libre, se le asigna **de inmediato** el pendiente más antiguo.
3. Un evento desconocido (por ejemplo, un error de tipeo como `PEDIDO_LSTO`) lanza `IllegalArgumentException`. Nunca se ignora en silencio.
4. Los componentes no se llaman entre sí. Toda la comunicación pasa por el mediador.

## Tu misión

Este proyecto implementa el patrón **Mediator** dentro de la tienda en línea **MercaSENA**. El código *compila*, pero tiene **errores sembrados**: algunos los detectan las pruebas que ya existen y otros **no**. Tu trabajo es encontrarlos todos, demostrarlos con pruebas y corregirlos con ayuda de la IA, sin perder el control técnico.

> La fuente de verdad son las **reglas de negocio** de este README. La IA no las conoce si no se las das.

## Protocolo de trabajo (obligatorio)

1. **Prepara el repositorio.** Crea un repositorio en GitHub con este proyecto y haz el primer commit sin cambios: `git commit -m "chore: estado inicial"`.
2. **Predice sin IA (20 min).** Lee este README y el código. Escribe tus hipótesis en `BITACORA_IA.md`, sección 1.
3. **Ejecuta las pruebas.** Corre `mvn test` o las pruebas desde IntelliJ / Eclipse. Anota cuáles fallan.
4. **Demuestra cada error con una prueba.** Por cada error que encuentres, incluidos los que las pruebas actuales no detectan, escribe primero una prueba que **falle**. Haz commit: `test: demuestra <error>`.
5. **Consulta al jurado de IAs.** Envía el mismo prompt a ChatGPT, Gemini y DeepSeek. Usa el prompt de 5 piezas: contexto, tarea, restricciones, formato y criterio de verificación. Registra en la bitácora en qué coincidieron y en qué no.
6. **Corrige.** Aplica la corrección que **tú** entiendes y puedes explicar. La prueba debe pasar. Haz commit: `fix: corrige <error>`.
7. **Refactoriza con IA.** Pide a la IA una mejora de legibilidad que no cambie el comportamiento. Todas las pruebas deben seguir en verde. Haz commit: `refactor: ...`.
8. **Revisa la seguridad.** Pregúntate qué podría hacer un usuario malicioso con este código y anota tu respuesta en la bitácora.
9. **Prepara la defensa.** El instructor te pedirá explicar, **sin IA**, cualquier línea que hayas cambiado.

## Cómo ejecutar

```bash
mvn test
```

Requisitos: JDK 17 o superior y Maven 3.9 o superior, o el Maven que trae IntelliJ IDEA o Eclipse.

## Qué NO hacer

- No borres ni debilites pruebas para que pasen.
- No pegues el proyecto completo en una IA sin explicarle las reglas de negocio.
- No aceptes una corrección que no sabes explicar.

## Referencia del patrón

- https://refactoring.guru/es/design-patterns/mediator
