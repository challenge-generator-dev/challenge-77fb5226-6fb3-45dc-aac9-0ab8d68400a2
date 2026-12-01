# Desarrollo de API REST para catálogo de productos

El objetivo es desarrollar una API REST que permita gestionar un catálogo de productos, incluyendo validaciones para asegurar la integridad de los datos. La API debe manejar productos con atributos como nombre, precio, stock y categoría. Se deben prohibir precios negativos y nombres duplicados. El sistema debe decidir cómo estructurar los datos y qué hacer cuando una validación falla.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | API REST de catalogo de productos con validaciones |
| **Nivel** | junior-l2 |
| **Tipo** | practical |
| **Tiempo estimado** | 8 horas |

## Stack

- **Lenguaje:** Java
- **Framework:** Spring Boot 3.5
- **Version:** Java 21

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Tener el proyecto base del reto funcionando en tu máquina: clonar el repositorio, instalar las herramientas y verificar que compila y arranca antes de empezar a practicar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Instala las herramientas para ejecutar el proyecto: JDK 17+ y Maven 3.9+.
- Clona el repositorio del reto (el enlace viene en la entrega del reto y en la sección "Repositorio del Proyecto" del PDF) y ábrelo en tu IDE.
- Instala las dependencias y compila ejecutando `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` en la raíz del repositorio.
- Confirma que el comando termina sin errores: el proyecto arranca y sus pruebas corren.
- Ubica los archivos de práctica: son los que contienen `TODO(reto)` (búscalos en el repositorio). Lee el README.md y el AGENTS.md antes de empezar.

**Entregable:** El proyecto compila/arranca sin errores con `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package`.

<details>
<summary>Pistas de conocimiento</summary>

- Los archivos con `TODO(reto)` son el ejercicio: el resto del repositorio ya está resuelto y no hace falta tocarlo.
- Si el comando de verificación falla, revisa la versión de las herramientas instaladas antes de modificar código.
- AGENTS.md describe el reto, el comando de verificación y las reglas del repositorio.

</details>

### Fase 1: Definición de la estructura de datos

**Objetivo:** Definir la estructura de datos para los productos, incluyendo atributos y validaciones.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Identificar los atributos necesarios para un producto (nombre, precio, stock, categoría).
- Establecer las validaciones para cada atributo (prohibir precios negativos y nombres duplicados).
- Decidir cómo estructurar los datos para asegurar la integridad y consistencia.

**Entregable:** Especificación de la estructura de datos para los productos, incluyendo atributos y validaciones.

<details>
<summary>Pistas de conocimiento</summary>

- Considera cómo representar los datos en el dominio del catálogo de productos.
- Piensa en las posibles validaciones y cómo implementarlas.

</details>

### Fase 2: Implementación de la API REST

**Objetivo:** Implementar la API REST para gestionar los productos, incluyendo las validaciones definidas.

**Tiempo estimado:** 4 horas

**Instrucciones:**

- Crear los endpoints necesarios para CRUD (Crear, Leer, Actualizar, Eliminar) productos.
- Implementar las validaciones definidas en la fase anterior.
- Asegurar que la API maneje correctamente los casos de error.

**Entregable:** API REST funcional con endpoints para CRUD de productos y validaciones implementadas.

<details>
<summary>Pistas de conocimiento</summary>

- Utiliza el marco de trabajo del lenguaje principal para crear la API.
- Considera cómo manejar los errores y proporcionar respuestas adecuadas.

</details>

### Fase 3: Pruebas unitarias

**Objetivo:** Escribir pruebas unitarias para asegurar la funcionalidad y las validaciones de la API.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Escribir pruebas unitarias para cada endpoint de la API.
- Asegurar que las pruebas cubren los casos de éxito y los casos de error.
- Verificar que las validaciones se aplican correctamente.

**Entregable:** Conjunto de pruebas unitarias que cubren la funcionalidad y las validaciones de la API.

<details>
<summary>Pistas de conocimiento</summary>

- Utiliza el framework de pruebas del lenguaje principal para escribir las pruebas.
- Considera cómo simular diferentes escenarios de prueba.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué es una API REST y cuáles son sus componentes principales?
- **paraQueSirve**: ¿Para qué sirve la validación de datos en una API REST?
- **comoSeUsa**: ¿Cómo se implementan las validaciones en una API REST?
- **erroresComunes**: ¿Cuáles son los errores comunes al implementar una API REST y cómo se pueden evitar?

## Criterios de Evaluacion

- Definición correcta de la estructura de datos para los productos.
- Implementación de la API REST con endpoints para CRUD de productos.
- Implementación de las validaciones definidas.
- Manejo correcto de los casos de error en la API.
- Escritura de pruebas unitarias que cubren la funcionalidad y las validaciones de la API.

## Mapa de fases

La **Fase 0** es clonar el repositorio, instalar dependencias y correr las pruebas de aceptacion: todas fallan porque la logica de cada pieza esta pendiente.

| Fase | Pieza (skill) | Archivo:simbolo | Criterios | Prueba | Comando |
|------|---------------|-----------------|-----------|--------|---------|
| f1 — Definición de la estructura de datos | Definición de modelos de dominio con validaciones básicas | — | La estructura de datos del producto está definida con atributos claros y validaciones básicas.; Se han especificado los tipos de datos y restricciones para cada atributo. | — | — |
| f2 — Implementación de la API REST | Implementación de lógica de negocio para gestión de productos | `src/main/java/application/ProductService.java:ProductService` | La API REST permite crear, leer, actualizar y eliminar productos.; Las validaciones definidas en la estructura de datos se aplican correctamente en los endpoints. | — | — |
| f2 — Implementación de la API REST | Implementación de endpoints REST para gestión de productos | `src/main/java/infrastructure/inbound/ProductController.java:ProductController` | La API REST permite crear, leer, actualizar y eliminar productos.; Las validaciones definidas en la estructura de datos se aplican correctamente en los endpoints. | — | — |
| f3 — Pruebas unitarias | Pruebas unitarias para la lógica de negocio | — | Las pruebas unitarias cubren los casos de éxito y error para cada endpoint.; Las validaciones de la estructura de datos se prueban exhaustivamente. | — | — |
| f3 — Pruebas unitarias | Pruebas unitarias para endpoints REST | `src/main/java/infrastructure/inbound/ProductController.java:ProductControllerTest` | Las pruebas unitarias cubren los casos de éxito y error para cada endpoint.; Las validaciones de la estructura de datos se prueban exhaustivamente. | — | — |

## Pruebas de aceptacion

Las pruebas de aceptacion (columna "Prueba" de la tabla) son de **solo lectura**: definen que significa "listo". No las edites, no las borres y no les agregues `skip`; lo que se resuelve es el codigo de cada pieza.

## Verificacion

El proyecto esta listo para trabajar cuando este comando corre sin errores:

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

---

*Reto generado automaticamente por Challenge Generator - Pragma*
