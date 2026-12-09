# Práctica 11: Arreglos de Objetos, Matrices y Datos por Consola (`CentroDistribucion`)
**Introducción a las Ciencias de la Computación (Semestre 2027-1)**  
**Facultad de Ciencias, UNAM**

---

## Datos del alumno

> **Nota de privacidad:** Si publicas tu proyecto en un repositorio público de GitHub, **no es necesario que incluyas esta sección** en este archivo para proteger tu privacidad. Es suficiente con que tus datos completos estén registrados en la entrega directa de Google Classroom.

- **Nombre completo:** César Edahi Guajardo Barretp
- **Correo institucional:** [edahiguajardo@ciencias.unam.mx]

---

## Descripción de la práctica

>Este proyecto modela un sistema de gestión y análisis logístico de cargas semanales para un centro de distribución en Java, aplicando programación orientada a objetos, manejo de arreglos unidimensionales y matrices bidimensionales, ordenamiento y lectura de argumentos por línea de comandos:

>Dia (Enum): Define los días de la semana para indexar de forma segura las cargas diarias.

>RutaReparto: Modela cada ruta individual encapsulando su clave, destino y su arreglo de cargas diarias en kilogramos, permitiendo calcular su total semanal, promedio y peso por día.

>CentroDistribucion: Administra el conjunto de rutas de un centro, permitiendo buscar rutas por clave, sumar las cargas de un día específico , identificar la ruta con mayor carga y ordenarlas de mayor a menor.

>AnalisisCarga: Clase utilitaria con métodos estáticos para calcular promedios por ruta, promedios generales de matrices de carga, totales por día e identificar el índice de mayor carga.

>ReporteCentro: Programa ejecutable por consola (main) que procesa el nombre de un centro y sus registros de peso recibidos como argumentos para generar un resumen rápido de promedio y carga total.

>PruebaDistribucion: Ejecuta pruebas de cada método descrito anteriormente.

---

## Comandos para compilar, ejecutar y documentar

Ejecuta los siguientes comandos desde la terminal ubicado en la raíz de esta carpeta:

### 1. Compilación
```bash
<javac -d bin src/*.java>
```

### 2. Ejecución de pruebas (`PruebaDistribucion`) y programa por consola (`ReporteCentro`)
```bash
<java -cp bin PruebaDistribucion>
<java -cp bin ReporteCentro *datos de cargas*>
```

### 3. Generación de documentación Javadoc
*(Asegúrate de haber creado los comentarios Javadoc con `@param` y `@return` de todos los constructores y métodos que implementaste antes de ejecutar el comando.)*
```bash
<javadoc -d doc -author -version src/*.java>
```

---

## Evidencia de ejecución

Copia y pega aquí la salida completa de `PruebaDistribucion` (incluyendo tus verificaciones en `[OK]` y tu prueba personalizada) y las ejecuciones de `ReporteCentro` (sin argumentos suficientes, con `Norte` y con `Centro Sur`):

```text
================================================================================
  ICC 2027-1 | VERIFICACION DE PRUEBAS: CENTRO DE DISTRIBUCION (PRACTICA 11)
================================================================================

>>> 1. PROBANDO ANALISIS TABULAR DE CARGAS (MATRIZ 2D):
[OK]    [1.1a] Promedio de Ruta-1 == 20.4
[OK]    [1.1b] Promedio de cargas[0] (Ruta-0) == 12.4
[OK]    [1.1c] Promedio ante null o arreglo vacio == 0.0
[OK]    [1.2] Arreglo de promedios por fila == { 12.4, 20.4, 10.4 }.
[OK]    [1.3a] Total de Dia.MARTES == 39.0 
[OK]    [1.3a] Total de Dia.MIERCOLES == 47.5 
[OK]    [1.3b] Total de Dia Null y matriz null == 0.0 
[OK]    [1.4a] indice de ruta con mayor carga semanal == 1 
[OK]    [1.4b] indice de ruta con mayor carga semanal ==  -1 

>>> 2. PROBANDO RUTAREPARTO (OBJETO PARA UNA FILA):
[OK]    [2.1a] Clave y destino en ruta0
[OK]    [2.1b] Peso de Dia.LUNES == 10.5, Dia.MIERCOLES == 14.5 y null == 0.0.
[OK]    2.2b] Promedio diario de ruta0 == 12.4.
[OK]    2.3] toString() de ruta0 contiene Ruta-0 Monterrey 62.0

>>> 3. PROBANDO CENTRODISTRIBUCION (TRANSFORMANDO TABLAS A OBJETOS):
[OK]    [2.4a] Cantidad == 3 y destino[1] == Guadalajara
[OK]    [2.4b] Obtener la RutaReparto con indice fuera de rango (10 o -1) devuelve null
[OK]    [2.5]  Buscar Ruta-1 devuelve indice 1; buscar Ruta-9 devuelve -1.
[OK]    [2.6a] Total del centro para Dia.MARTES == 39.0 y Dia.MIERCOLES == 47.5.
[OK]    [2.6b] La ruta con mayor carga semanal es el objeto cuya clave es Ruta-1

>>> 4. PROBANDO RETO (COPIA Y ORDENAMIENTO POR CARGA SEMANAL):
[OK]    [4.1a] El arreglo devuelto tiene tamano 3
Rutas Ordenada: 

Ruta-1 (Guadalajara)
Ruta-0 (Monterrey)
Ruta-2 (Oaxaca)

Rutas Originales: 

Ruta-0 (Monterrey)
Ruta-1 (Guadalajara)
Ruta-2 (Oaxaca)


================================================================================
  RESUMEN FINAL: 19 de 19 pruebas exitosas.
================================================================================
Ruta-0 (Cuernavaca)
Ruta-1 (Pachuca)
Ruta-2 (Querétaro)
 Total: 49.0
 Rutas Ordenadas: 
Ruta-1 (Pachuca)
Ruta-0 (Cuernavaca)
Ruta-2 (Querétaro)

```

cesarguajardo@pop-os:~/unam/INTRO_CC/PRACTICAS_JAVA/Practica_11$ java -cp bin ReporteCentro Norte 12.0 15.5 14.0 18.5 15.0
Norte: Promedio: 15.0 Total:75.0
cesarguajardo@pop-os:~/unam/INTRO_CC/PRACTICAS_JAVA/Practica_11$ java -cp bin ReporteCentro Sur 39.5 30.0 47.5 42.5 47.5
Sur: Promedio: 41.4 Total:207.0
cesarguajardo@pop-os:~/unam/INTRO_CC/PRACTICAS_JAVA/Practica_11$ java -cp bin ReporteCentro  39.5  47.5 42.5 
39.5: Promedio: 45.0 Total:90.0
cesarguajardo@pop-os:~/unam/INTRO_CC/PRACTICAS_JAVA/Practica_11$ java -cp bin ReporteCentro
Favor de incluir al menos el nombre del centro y un registro
cesarguajardo@pop-os:~/unam/INTRO_CC/PRACTICAS_JAVA/Practica_11$ 
---

## Preguntas de reflexión

1. **En la Parte 1 (`AnalisisCarga`), el cálculo de promedios por ruta pudo apoyarse directamente en un método diseñado para arreglos unidimensionales (`double[]`), mientras que la suma de un día específico necesitó un ciclo explícito recorriendo ruta por ruta. Explica por qué ocurre esta diferencia según la forma en que Java representa una matriz (`double[][]`).**
   > A diferencia del arreglo unidimensional, la matriz esta compuesto por columnas, las columnas no existen como un arreglo independiente en memoria
   >son elementos de la supraestructura bidimensional (matriz), por lo que para accesar elementos contenidos dentro de las columnas es necesario recorrer cada fila y extraer el valor requerido.

2. **En la Parte 2.5 (`CentroDistribucion`), ¿tu implementación considera `"Ruta-0"` como algo diferente a `"ruta-0"`? Justifica qué ocurre con tu código en ese caso y qué pasaría si compararas cadenas usando `==` en lugar del método adecuado de `String`.**
   > Sí, mi implementación considera "Ruta-0" y "ruta-0" como claves diferentes. Esto ocurre porque se utiliza el método equals(), este distingue entre mayúsculas y minúsculas , comparando el valor exacto de cada carácter (para ignorar mayúsculas/minúsculas habría que usar equalsIgnoreCase()).

   >Por otro lado, si se compararan  con el operador == , se estarían comparando las direcciones de memoria  en lugar de su contenido de texto, esta comparación devolvería false.


3. **Al ejecutar `ReporteCentro` desde la terminal con los datos de `Norte` y de `Centro Sur`, ¿qué efecto tiene escribir comillas alrededor de `"Centro Sur"` sobre el arreglo `String[] args` que recibe `main`, y por qué en `ReporteCentro` basta revisar `args.length` sin necesidad de verificar `args == null`?**
   > Si queremos usar como argumento una cadena de texto compuesta por dos o más palabras, es necesario que se encierren en comillas para que sea considerado como un solo elemento
   >de otra forma esta cadena es considerada como más de un elemento y ocuparía el espacio de los elementos double y mandaría un error.

4. **En `RutaReparto` y `CentroDistribucion` cada objeto guarda su propia información en atributos, pero ¿consideraste necesario definir atributos o crear instancias con `new` para usar `AnalisisCarga`? Explica cómo decidiste diseñar e invocar sus métodos y por qué.**
   > No le asigné uatributos a Analisis de carga porque todos sus métodos solamente hacen uso de lo que se les pasa como argumento, no necesita guardar ningún estado.
   >Sus métodos son estáticos porque no dependen de la creación de un objeto para usarse.

---

## Comentarios adicionales sobre tu experiencia

Agrega aquí cualquier observación pertinente sobre el desarrollo de la práctica (por ejemplo: qué decisiones tomaste al diseñar tus métodos, qué partes te costaron más trabajo o dónde te atoraste).
> Me costó mucho trabajo aplicarl el bubble sort, necesito practicar más estos algoritmos de ordenamiento para poder visualizar mejor como se mieven las piezas.
