# Práctica 12: Herencia, Polimorfismo, Clases Abstractas e Interfaces
**Introducción a las Ciencias de la Computación (Semestre 2027-1)**  
**Facultad de Ciencias, UNAM**

---

## Datos de entrega

> **Nota:** Esta práctica se puede trabajar en parejas o de manera individual. Si trabajas en pareja, registra también los datos de tu compañero(a) y recuerda que ambos deben subir su archivo `.zip` indicando el nombre de su compañero(a) en `@author` y en este archivo.

- **Nombre completo:** [Escribe aquí tu nombre completo]
- **Número de cuenta:** [Escribe aquí tu número de cuenta]
- **Correo institucional:** [tu_correo@ciencias.unam.mx]
- **Compañero(a) de equipo (si trabajaste en pareja):** [Nombre completo y número de cuenta, o "Trabajo individual"]

---

## Comandos para compilar, ejecutar y documentar

Ejecuta los siguientes comandos desde la terminal ubicado en la raíz de esta carpeta (`practica12/`):

### 1. Compilación
```bash
<Indicar comando>
```

### 2. Ejecución de pruebas (`PruebaMensajeria`)
```bash
<Indicar comando>
```

### 3. Generación de documentación Javadoc
*(Asegúrate de haber agregado comentarios Javadoc con `@param`, `@return` y `@author` antes de ejecutar el comando.)*
```bash
<Indicar comando>
```

---

## Evidencia de ejecución

Pega aquí la salida completa de `PruebaMensajeria` en terminal mostrando todas las verificaciones en `[OK]`:

```text
[Pega aquí la salida de tu terminal]
```

---

## Consideraciones de diseño y análisis de pruebas

### Parte 1.2 (`Envio` --- `probarEnvio`)
- **a)** ¿En qué línea(s) de `probarEnvio()` se invoca por segunda vez `marcarEntregado()` sobre un mismo envío?
  > 67
- **b)** ¿Por qué debe verificarse que esa segunda llamada devuelva `false`?
  > Para asegurarse que el valor booleano no vuelva a establecerse como false, y que se que quede "entregado"

### Parte 1.3 (`EnvioOrdinario` --- `probarEnvioOrdinario`)
Un compañero propone evitar la llamada a `super` escribiendo `return getTarifaBase() * 0.85;` cuando se entregue en sucursal:
- **a)** ¿Qué valor exacto devolvería esa propuesta para `e1` en lugar de `85.0`?

  > 34.0
- **b)** ¿En qué línea(s) de `probarEnvioOrdinario()` se detectaría el fallo?
  > 88
- **c)** Considerando las validaciones de `Envio`, ¿podría existir algún envío válido donde esa fórmula errónea coincida con el costo real? Justifica brevemente.
  > No, porque necesitaria que pesoKg fuera igual a 0 y en las validaciones establecimos que el peso mínimo seŕia 1.0.

### Parte 1.4 (`EnvioExpress` --- `probarEnvioExpress`)
- **a)** ¿En qué línea(s) de `probarEnvioExpress()` se intenta asegurar el paquete que rebasa los `25.0 kg`?
  > 125
- **b)** ¿Por qué conviene verificar tanto el retorno booleano de `activarSeguroFragil(true)` como que `calcularCosto()` permanezca sin cargo extra?
  > Se debe hacer esa verificaición porque para garantizar que el estado interno del objeto no haya sido cambiado por error antes de retornar el valor esperado.

### Parte 1.5 (`EnvioInternacional` --- Consideraciones de diseño)
Explica tus decisiones para modelar los paquetes internacionales: ¿utilizaste herencia (y respecto a qué clase) o no, y por qué?, ¿qué datos adicionales incluiste y qué reglas particulares definiste para considerar válido el estado de un objeto?
> [Escribe aquí tu explicación]

### Parte 2.2 (`CentroMensajeria` --- `probarCentroMensajeria`)
Supón que en `asegurarExpressPendientes()` alguien convierte directamente cada elemento no nulo con `(EnvioExpress) envios[i]` sin verificar antes su tipo:
- **a)** ¿Ese cambio provocaría un error de compilación o de ejecución al correr `probarCentroMensajeria()`?
  > [Escribe aquí tu respuesta]
- **b)** ¿En qué elemento del arreglo de prueba fallaría?
  > [Escribe aquí tu respuesta]
- **c)** ¿Por qué en `calcularTotalEnvios()` no se necesita usar `instanceof` ni hacer una conversión (*cast*)?
  > [Escribe aquí tu respuesta]

### Parte 3.3 (`UnidadReparto` --- Experimento de error con clase abstracta)
- **a)** ¿Por qué conviene declarar `UnidadReparto` como `abstract` y qué implicaría en el dominio si se dejara como una clase concreta?
  > [Escribe aquí tu respuesta]
- **b)** Reporte del experimento intentando crear directamente `new UnidadReparto(...)` en `PruebaMensajeria.java` *(recuerda dejar comentada la instrucción en el código antes de entregar)*:
  - **Tipo de error:** [Compilación / Ejecución]
  - **Código propuesto:**
    ```java
    // [Pega aquí la instrucción que probaste]
    ```
  - **Mensaje mostrado en consola:**
    ```text
    [Pega aquí el mensaje de error completo]
    ```

### Parte 4.1 (`Imprimible` --- `probarImprimibles`)
- **a)** ¿Qué tipos de objetos del sistema se pueden agregar en un arreglo de tipo `Imprimible[]`?
  > [Escribe aquí tu respuesta]
- **b)** ¿En qué método y línea(s) de `PruebaMensajeria.java` se prueba esto?
  > [Escribe aquí tu respuesta]
- **c)** Si dentro de `imprimirFichas(Imprimible[] elementos)` alguien escribiera `elementos[i].calcularCosto()` argumentando que en el arreglo hay envíos, ¿qué ocurriría al compilar y por qué?
  > [Escribe aquí tu respuesta]

---

## Comentarios adicionales

Agrega aquí cualquier observación sobre el desarrollo de la práctica (decisiones de diseño en `EnvioInternacional` o `Asegurable`, dificultades encontradas, etc.).
> [Escribe aquí tus comentarios]
