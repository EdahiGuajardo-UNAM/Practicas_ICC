# Práctica 11: Arreglos de Objetos, Matrices y Datos por Consola (`CentroDistribucion`)
**Introducción a las Ciencias de la Computación (Semestre 2027-1)**  
**Facultad de Ciencias, UNAM**

---

## Datos del alumno

> **Nota de privacidad:** Si publicas tu proyecto en un repositorio público de GitHub, **no es necesario que incluyas esta sección** en este archivo para proteger tu privacidad. Es suficiente con que tus datos completos estén registrados en la entrega directa de Google Classroom.

- **Nombre completo:** [Escribe aquí tu nombre completo]
- **Número de cuenta:** [Escribe aquí tu número de cuenta]
- **Correo institucional:** [tu_correo@ciencias.unam.mx]

---

## Descripción de la práctica

Breve descripción de tu diseño de clases y de las pruebas implementadas.
>

---

## Comandos para compilar, ejecutar y documentar

Ejecuta los siguientes comandos desde la terminal ubicado en la raíz de esta carpeta:

### 1. Compilación
```bash
<Indicar comando>
```

### 2. Ejecución de pruebas (`PruebaDistribucion`) y programa por consola (`ReporteCentro`)
```bash
<Indicar comando>
```

### 3. Generación de documentación Javadoc
*(Asegúrate de haber creado los comentarios Javadoc con `@param` y `@return` de todos los constructores y métodos que implementaste antes de ejecutar el comando.)*
```bash
<Indicar comando>
```

---

## Evidencia de ejecución

Copia y pega aquí la salida completa de `PruebaDistribucion` (incluyendo tus verificaciones en `[OK]` y tu prueba personalizada) y las ejecuciones de `ReporteCentro` (sin argumentos suficientes, con `Norte` y con `Centro Sur`):

```text
[Pega aquí la salida de tu terminal]
```

---

## Preguntas de reflexión

1. **En la Parte 1 (`AnalisisCarga`), el cálculo de promedios por ruta pudo apoyarse directamente en un método diseñado para arreglos unidimensionales (`double[]`), mientras que la suma de un día específico necesitó un ciclo explícito recorriendo ruta por ruta. Explica por qué ocurre esta diferencia según la forma en que Java representa una matriz (`double[][]`).**
   > [Escribe aquí tu respuesta]

2. **En la Parte 2.5 (`CentroDistribucion`), ¿tu implementación considera `"Ruta-0"` como algo diferente a `"ruta-0"`? Justifica qué ocurre con tu código en ese caso y qué pasaría si compararas cadenas usando `==` en lugar del método adecuado de `String`.**
   > [Escribe aquí tu respuesta]

3. **Al ejecutar `ReporteCentro` desde la terminal con los datos de `Norte` y de `Centro Sur`, ¿qué efecto tiene escribir comillas alrededor de `"Centro Sur"` sobre el arreglo `String[] args` que recibe `main`, y por qué en `ReporteCentro` basta revisar `args.length` sin necesidad de verificar `args == null`?**
   > [Escribe aquí tu respuesta]

4. **En `RutaReparto` y `CentroDistribucion` cada objeto guarda su propia información en atributos, pero ¿consideraste necesario definir atributos o crear instancias con `new` para usar `AnalisisCarga`? Explica cómo decidiste diseñar e invocar sus métodos y por qué.**
   > [Escribe aquí tu respuesta]

---

## Comentarios adicionales sobre tu experiencia

Agrega aquí cualquier observación pertinente sobre el desarrollo de la práctica (por ejemplo: qué decisiones tomaste al diseñar tus métodos, qué partes te costaron más trabajo o dónde te atoraste).
> [Escribe aquí tus comentarios]
