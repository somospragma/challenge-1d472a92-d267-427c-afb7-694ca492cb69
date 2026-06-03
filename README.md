# Diseño de un servicio webflux robusto y escalable

Debes diseñar y desarrollar un servicio webflux que maneje múltiples entradas de flujo de varias ramas sin saturaciones. El servicio recibirá solicitudes de tres canales diferentes: web, móvil y API externa. Cada solicitud debe ser persistida con una clave de idempotencia para evitar duplicados. El servicio debe ser capaz de manejar backpressure y recuperarse automáticamente ante caídas del consumidor downstream.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Servicios robustos y escalables en webflux |
| **Nivel** | advanced-l2 |
| **Tipo** | practical |
| **Tiempo estimado** | 8 horas |

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Obtener el proyecto base funcional enviando el Código Base a un asistente de IA, que lo analizará, corregirá errores y generará un ZIP listo para usar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Asegúrate de tener instalado para ejecutar el proyecto: Un IDE o editor de código.
- Copia todo el contenido del campo **Código Base** de este reto — incluyendo el texto de instrucciones que aparece al inicio.
- Abre un asistente de IA (Claude en claude.ai, ChatGPT o Gemini — se recomienda Claude), pega el contenido copiado en el chat y envíalo.
- El asistente analizará los archivos, corregirá errores y generará un archivo ZIP descargable. Descárgalo y extráelo en la carpeta donde quieras trabajar.
- Verifica que el proyecto arranca sin errores.

**Entregable:** El proyecto compila/arranca sin errores.

<details>
<summary>Pistas de conocimiento</summary>

- Copia el Código Base completo incluyendo el texto de instrucciones al inicio — esas instrucciones le indican al asistente exactamente qué hacer con los archivos.
- Si el asistente no genera el ZIP automáticamente al terminar el análisis, escríbele: "genera el ZIP ahora".
- Si el proyecto tiene errores al arrancar, comparte el mensaje de error con el mismo asistente para que lo corrija.

</details>

### Fase 1: Canal de entrada operativo

**Objetivo:** Implementar un canal de entrada que persista solicitudes con idempotencia.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Identificar los tres canales de entrada: web, móvil y API externa.
- Definir la estructura de la solicitud y la clave de idempotencia.
- Persistir cada solicitud con idempotencia para evitar duplicados.

**Entregable:** Servicio que acepta y persiste solicitudes de los tres canales con idempotencia.

<details>
<summary>Pistas de conocimiento</summary>

- Considera cómo manejar diferentes formatos de solicitud de cada canal.
- Piensa en cómo garantizar que la persistencia sea idempotente.

</details>

### Fase 2: Consolidación de canales

**Objetivo:** Consolidar los tres canales de entrada sin pérdida de datos ante backpressure de uno.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Implementar la consolidación de los tres canales de entrada.
- Asegurar que no haya pérdida de datos ante backpressure de uno de los canales.

**Entregable:** Servicio que consolida solicitudes de los tres canales sin pérdida de datos ante backpressure.

<details>
<summary>Pistas de conocimiento</summary>

- Considera cómo manejar la backpressure de cada canal.
- Piensa en cómo garantizar que no haya pérdida de datos.

</details>

### Fase 3: Recuperación automática

**Objetivo:** Implementar recuperación automática ante caída del consumidor downstream sin reprocesar solicitudes emitidas.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Implementar la recuperación automática del servicio ante caída del consumidor downstream.
- Asegurar que no se reprocesen solicitudes ya emitidas.

**Entregable:** Servicio que se recupera automáticamente ante caída del consumidor downstream sin reprocesar solicitudes emitidas.

<details>
<summary>Pistas de conocimiento</summary>

- Considera cómo detectar la caída del consumidor downstream.
- Piensa en cómo garantizar que no se reprocesen solicitudes ya emitidas.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué es la idempotencia y cómo se aplica en este servicio?
- **paraQueSirve**: ¿Para qué sirve la consolidación de canales en este servicio?
- **comoSeUsa**: ¿Cómo se usa la recuperación automática en este servicio?
- **erroresComunes**: ¿Cuáles son los errores comunes al manejar backpressure en este servicio?
- **queDecisionesImplica**: ¿Qué decisiones implica la recuperación automática ante caída del consumidor downstream?

## Criterios de Evaluacion

- Implementación de un canal de entrada que persista solicitudes con idempotencia.
- Consolidación de solicitudes de los tres canales sin pérdida de datos ante backpressure.
- Recuperación automática del servicio ante caída del consumidor downstream sin reprocesar solicitudes emitidas.

---

*Reto generado automaticamente por Challenge Generator - Pragma*
