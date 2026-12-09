/**
 * Pruebas para las clases: Dia, AnalisisCarga, RutaReparto y
 * CentroDistribucion. 
 *
 * @author [Tu Nombre]
 * @version 1.0
 */
public class PruebaDistribucion {

    
    private static int pruebasExitosas = 0;
    private static int totalPruebas = 0;

    /**
     * Ejecuta las verificaciones de las Partes 1, 2 y 4, ademas de tu prueba propia.
     *
     * @param args Argumentos de linea de comandos.
     */
    public static void main(String[] args) {
        /* 
         * Completa cada bloque usando el metodo auxiliar verificar(...)
         *  conforme avances en la implementacion de cada inciso.
        */
        System.out.println("================================================================================");
        System.out.println("  ICC 2027-1 | VERIFICACION DE PRUEBAS: CENTRO DE DISTRIBUCION (PRACTICA 11)");
        System.out.println("================================================================================\n");

        // ---------------------------------------------------------------------
        // PARTE 1: ANALISIS TABULAR DE CARGAS (MATRIZ 2D Y ENUM DIA)
        // ---------------------------------------------------------------------
        System.out.println(">>> 1. PROBANDO ANALISIS TABULAR DE CARGAS (MATRIZ 2D):");
        double[][] cargas = {
            { 10.5, 12.0, 14.5, 11.5, 13.5 }, // Ruta-0: Suma = 62.0, Prom = 12.4
            { 20.5, 18.0, 22.5, 19.5, 21.5 }, // Ruta-1: Suma = 102.0, Prom = 20.4
            {  8.5,  9.0, 10.5, 11.5, 12.5 }  // Ruta-2: Suma = 52.0, Prom = 10.4
        };

        // Ejemplo de prueba para Parte 1:
        double promR1 = AnalisisCarga.calcularPromedio(cargas[1]); // Invoca aqui tu metodo de 1.1 con cargas[1]
        verificar("[1.1a] Promedio de Ruta-1 == 20.4", Math.abs(promR1 - 20.4) < 1e-9, "Obtenido: " + promR1);

        // POR HACER — Implementa y verifica cada caso conforme resuelves los incisos:
        // [1.1a] Promedio de cargas[1] (Ruta-1) == 20.4 y cargas[0] (Ruta-0) == 12.4.
        double promR0 = AnalisisCarga.calcularPromedio(cargas[0]); 

        verificar("[1.1b] Promedio de cargas[0] (Ruta-0) == 12.4", Math.abs(promR0 - 12.4) < 1e-9, "Obtenido: " + promR0);


        // [1.1b] Promedio ante null o arreglo vacio == 0.0.
        double promNull = AnalisisCarga.calcularPromedio(null);
        double promVacio = AnalisisCarga.calcularPromedio(new double[0]);

        verificar("[1.1c] Promedio ante null o arreglo vacio == 0.0",
            Math.abs(promNull - 0.0) < 1e-9 && Math.abs(promVacio - 0.0) < 1e-9,
            "Obtenido: null=" + promNull + ", vacio=" + promVacio);
        // [1.2]  Arreglo de promedios por fila == { 12.4, 20.4, 10.4 }.

        // [1.2] Arreglo de promedios por fila == { 12.4, 20.4, 10.4 }.
        double[] promFila = AnalisisCarga.calcularPromedioMatriz(cargas);

        boolean esIgual = promFila != null
                && promFila.length == 3
                && Math.abs(promFila[0] - 12.4) < 1e-9
                && Math.abs(promFila[1] - 20.4) < 1e-9
                && Math.abs(promFila[2] - 10.4) < 1e-9;

        verificar("[1.2] Arreglo de promedios por fila == { 12.4, 20.4, 10.4 }.",
            esIgual,
            "Obtenido: " + java.util.Arrays.toString(promFila));



        // [1.3a] Total de Dia.MARTES == 39.0 y Dia.MIERCOLES == 47.5.

        double sumaDia1= AnalisisCarga.totalDia(cargas, Dia.MARTES);
        double sumaDia2= AnalisisCarga.totalDia(cargas, Dia.MIERCOLES);

        verificar("[1.3a] Total de Dia.MARTES == 39.0 ", Math.abs(sumaDia1- 39.0) < 1e-9, "Obtenido: " + sumaDia1);
        verificar("[1.3a] Total de Dia.MIERCOLES == 47.5 ", Math.abs(sumaDia2- 47.5) < 1e-9, "Obtenido: " + sumaDia2);


        // [1.3b] Total del dia ante dia null o matriz null == 0.0.

        double sumaDiaNull= AnalisisCarga.totalDia(null, null);

        verificar("[1.3b] Total de Dia Null y matriz null == 0.0 ", Math.abs(sumaDiaNull- 0.0) < 1e-9, "Obtenido: " + sumaDiaNull);


        // [1.4]  Indice de ruta con mayor carga semanal == 1 (y -1 si null).

        int indiceMayor =AnalisisCarga.indiceCargaMayor(cargas);
        verificar("[1.4a] indice de ruta con mayor carga semanal == 1 ", Math.abs(indiceMayor- 1) < 1e-9, "Obtenido: " + indiceMayor);


        int indiceMayorNull =AnalisisCarga.indiceCargaMayor(null);
        verificar("[1.4b] indice de ruta con mayor carga semanal ==  -1 ", Math.abs(indiceMayorNull- (-1)) < 1e-9, "Obtenido: " + indiceMayorNull);



        // ---------------------------------------------------------------------
        // PARTE 2.A: RUTAREPARTO (OBJETO PARA UNA FILA)
        // ---------------------------------------------------------------------
        System.out.println("\n>>> 2. PROBANDO RUTAREPARTO (OBJETO PARA UNA FILA):");

        // Ejemplo de prueba para Parte 2.A:
         RutaReparto ruta0 = new RutaReparto("Ruta-0", "Monterrey", cargas[0]);
        // POR HACER — Crea ruta0 = new RutaReparto("Ruta-0", "Monterrey", cargas[0]) y verifica:
        // [2.1a] Clave == "Ruta-0" y destino == "Monterrey".


         verificar("[2.1a] Clave y destino en ruta0", "Ruta-0".equals(ruta0.getClave()) && "Monterrey".equals(ruta0.getDestino()), "");


        // [2.1b] Peso de Dia.LUNES == 10.5, Dia.MIERCOLES == 14.5 y null == 0.0.
        double[] cargasPrueba=ruta0.getCargas();
        double cargaLunes=ruta0.pesoDia(Dia.LUNES);
        double cargaMiercoles=ruta0.pesoDia(Dia.MIERCOLES);
        double cargaNull=ruta0.pesoDia(null);

        verificar("[2.1b] Peso de Dia.LUNES == 10.5, Dia.MIERCOLES == 14.5 y null == 0.0.",
         Math.abs(cargaLunes-10.5) < 1e-9&&
         Math.abs(cargaMiercoles-14.5 )< 1e-9&&
         Math.abs(cargaNull-0.0 )< 1e-9,
         "Obtenido: "+ cargaLunes + " "+ cargaMiercoles + " " +  cargaNull);

        // [2.2a] Carga total semanal de ruta0 == 62.0.

        double cargaTotal0=ruta0.promedioCargas();
        // [2.2b] Promedio diario de ruta0 == 12.4.
        verificar("2.2b] Promedio diario de ruta0 == 12.4.",  Math.abs(cargaTotal0-12.4) < 1e-9, "Obtenido: " + cargaTotal0);
        // [2.3]  toString() de ruta0 contiene "Ruta-0", "Monterrey" y "62.0".
        String resumen=ruta0.toString();
        verificar("2.3] toString() de ruta0 contiene Ruta-0 "+ "Monterrey" + " 62.0" ,"Ruta-0, destino: Monterrey, total carga: 62.0".equals(resumen), "Obtenido:"+ resumen);


        // ---------------------------------------------------------------------
        // PARTE 2.B: CENTRODISTRIBUCION (TRANSFORMANDO TABLAS A OBJETOS)
        // ---------------------------------------------------------------------
        System.out.println("\n>>> 3. PROBANDO CENTRODISTRIBUCION (TRANSFORMANDO TABLAS A OBJETOS):");
        String[] claves = { "Ruta-0", "Ruta-1", "Ruta-2" };
        String[] destinos = { "Monterrey", "Guadalajara", "Oaxaca" };

        // Ejemplo de prueba para Parte 2.B:
        CentroDistribucion centro = new CentroDistribucion("Centro Sur", claves, destinos, cargas);

        // POR HACER — Crea centro = new CentroDistribucion("Centro Sur", claves, destinos, cargas) y verifica:
        // [2.4a] Cantidad de rutas == 3; obtener la RutaReparto del indice 1 tiene destino "Guadalajara"
        
        verificar("[2.4a] Cantidad == 3 y destino[1] == Guadalajara",
                  centro.cantidadRutas() == 3 && "Guadalajara".equals(centro.getRutas()[1].getDestino()),"");


        // [2.4b] Obtener la RutaReparto con indice fuera de rango (10 o -1) devuelve null.
        // [2.4b] Obtener la RutaReparto con indice fuera de rango (10 o -1) devuelve null.
        verificar("[2.4b] Obtener la RutaReparto con indice fuera de rango (10 o -1) devuelve null",
        centro.getRuta(10) == null && centro.getRuta(-1) == null,
        "Se esperaba null para indices 10 y -1");

        // [2.5]  Buscar "Ruta-1" devuelve indice 1; buscar "Ruta-9" devuelve -1.

        verificar("[2.5]  Buscar Ruta-1 devuelve indice 1; buscar Ruta-9 devuelve -1.",
        centro.buscarRuta("Ruta-1") == 1 && centro.buscarRuta("Ruta-9") == -1,
        "");
        // [2.6a] Total del centro para Dia.MARTES == 39.0 y Dia.MIERCOLES == 47.5.
        verificar("[2.6a] Total del centro para Dia.MARTES == 39.0 y Dia.MIERCOLES == 47.5.", centro.sumaRutasDia(Dia.MARTES)==39.0 && centro.sumaRutasDia(Dia.MIERCOLES)==47.5 ,"Obtenidos: "+centro.sumaRutasDia(Dia.MARTES) + "y" +  centro.sumaRutasDia(Dia.MIERCOLES));
        // [2.6b] La ruta con mayor carga semanal es el objeto cuya clave es "Ruta-1".
        verificar("[2.6b] La ruta con mayor carga semanal es el objeto cuya clave es Ruta-1", "Ruta-1".equals(centro.mayorCarga().getClave()), "Obtenido: "+ centro.mayorCarga().getClave());

        // ---------------------------------------------------------------------
        // PARTE 4 (RETO): COPIA Y ORDENAMIENTO POR CARGA SEMANAL
        // ---------------------------------------------------------------------
        System.out.println("\n>>> 4. PROBANDO RETO (COPIA Y ORDENAMIENTO POR CARGA SEMANAL):");

        // POR HACER:
        // [4.1a] El arreglo devuelto tiene tamano 3 y queda ordenado: Ruta-1, Ruta-0, Ruta-2.
        verificar("[4.1a] El arreglo devuelto tiene tamano 3", centro.ordenarRutas().length==3,"");
        System.out.println("Rutas Ordenada: " + "\n");
        System.out.println(centro.rutasToString(centro.ordenarRutas()));
        // [4.1b] El arreglo interno del centro conserva su orden original: Ruta-0, Ruta-1, Ruta-2.
        System.out.println("Rutas Originales: " + "\n");

        System.out.println(centro.rutasToString(centro.getRutas()));


        // Nota:  Aunque aqui se prueba con 3 rutas, tu metodo debe funcionar para cualquier
        //        cantidad de elementos (evita casos fijos con if/else); prueba otros tamanos.

        System.out.println("\n================================================================================");
        System.out.println("  RESUMEN FINAL: " + pruebasExitosas + " de " + totalPruebas + " pruebas exitosas.");
        System.out.println("================================================================================");

        // ---------------------------------------------------------------------
        // PRUEBA PERSONALIZADA (Parte 5.2):
        // Crea un CentroDistribucion con tu primer apellido y al menos 2 rutas propias,
        // imprime su resumen, el total de un dia y las rutas ordenadas por carga.
        // ---------------------------------------------------------------------

        CentroDistribucion centroPrueba = new CentroDistribucion(
            "Guajardo",
            new String[]{"Ruta-0", "Ruta-1", "Ruta-2"},
            new String[]{"Cuernavaca", "Pachuca", "Querétaro"},
            new double[][]{
                {20.0, 25.00, 15.7},
                {17.0, 35.0, 21.0},
                {12.0, 0.0, 38.9}
            }
        );
        System.out.println(centroPrueba.rutasToString(centroPrueba.getRutas()) + " Total: " + centroPrueba.sumaRutasDia(Dia.LUNES) + "\n" + " Rutas Ordenadas: "+ "\n" +centroPrueba.rutasToString(centroPrueba.ordenarRutas()));
    }

    /**
     * Registra y reporta en consola el resultado de una verificacion.
     *
     * @param descripcion Que comportamiento se esta evaluando.
     * @param condicion Resultado booleano esperado ({@code true} si pasa la prueba).
     * @param detalle Informacion diagnostica a mostrar solo si falla.
     */
    private static void verificar(String descripcion, boolean condicion, String detalle) {
        totalPruebas++;
        if (condicion) {
            pruebasExitosas++;
            System.out.println("[OK]    " + descripcion);
        } else {
            System.out.println("[FALLO] " + descripcion
                    + (detalle.isEmpty() ? "" : " -> " + detalle));
        }
    }
}
