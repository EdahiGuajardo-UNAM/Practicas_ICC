/**
 * Programa de verificacion para la Practica 12: Herencia, Polimorfismo,
 * Clases Abstractas e Interfaces.
 *
 * @author [Tu Nombre]
 * @version 1.0
 */
public class PruebaMensajeria {

    private static int pruebasExitosas = 0;
    private static int totalPruebas = 0;

    /*
     * Las pruebas estan organizadas en metodos por seccion. Conforme avances,
     * descomenta en main la llamada al metodo que deseas probar junto con el
     * cuerpo del metodo correspondiente al final de este archivo. 
     */

    /**
     * Punto de entrada de las pruebas automatizadas.
     *
     * @param args Argumentos de linea de comandos.
     */
    public static void main(String[] args) {
        System.out.println("================================================================================");
        System.out.println("  ICC 2027-1 | VERIFICACION DE PRUEBAS: MENSAJERIA Y FLOTA (PRACTICA 12)");
        System.out.println("================================================================================\n");

        // Descomenta cada llamada (junto con su metodo abajo) conforme avances:
         probarEnvio();
         probarEnvioOrdinario();
         probarEnvioExpress();
         probarEnvioInternacional();

        // probarCentroMensajeria();
        // probarFlotaReparto();
        // probarImprimibles();

        probarExtensionesPropias();

        System.out.println("\n================================================================================");
        System.out.println("  RESUMEN FINAL: " + pruebasExitosas + " de " + totalPruebas + " pruebas exitosas.");
        System.out.println("================================================================================");
    }

    // -------------------------------------------------------------------------
    // DESCOMENTA probarEnvio() AL COMPLETAR LA PARTE 1.1 Y 1.2
    // -------------------------------------------------------------------------
    
    private static void probarEnvio() {
        System.out.println(">>> 1.A PROBANDO CLASE BASE ENVIO:");
        Envio env0 = new Envio("ENV-00", -3.0, -10.0);
        verificar("[1.1a] Normalizacion de pesoKg (1.0) y tarifaBase (0.0)",
                Math.abs(env0.getPesoKg() - 1.0) < 1e-9 && Math.abs(env0.getTarifaBase() - 0.0) < 1e-9,
                "peso=" + env0.getPesoKg() + ", tarifa=" + env0.getTarifaBase());
        verificar("[1.2a] Costo base tras normalizar == 12.0",
                Math.abs(env0.calcularCosto() - 12.0) < 1e-9,
                "Obtenido: " + env0.calcularCosto());

        Envio env1 = new Envio("ENV-01", 2.5, 30.0);
        verificar("[1.2b] Costo base normal (2.5 kg, $30.0) == 60.0",
                Math.abs(env1.calcularCosto() - 60.0) < 1e-9,
                "Obtenido: " + env1.calcularCosto());
        verificar("[1.1b] Estado inicial pendiente (entregado == false)",
                !env1.isEntregado(),
                "entregado=" + env1.isEntregado());

        boolean primeraEntrega = env1.marcarEntregado();
        boolean segundaEntrega = env1.marcarEntregado();
        verificar("[1.1c] Primera llamada a marcarEntregado() devuelve true",
                primeraEntrega && env1.isEntregado(),
                "primera=" + primeraEntrega);
        verificar("[1.1d] Segunda llamada consecutiva a marcarEntregado() devuelve false",
                !segundaEntrega && env1.isEntregado(),
                "segunda=" + segundaEntrega);
        verificar("[1.1e] toString() incluye el codigo ENV-01",
                env1.toString() != null && env1.toString().contains("ENV-01"),
                "Obtenido: " + env1.toString());
    }


    // -------------------------------------------------------------------------
    // DESCOMENTA probarEnvioOrdinario() AL COMPLETAR LA PARTE 1.3
    // -------------------------------------------------------------------------

    private static void probarEnvioOrdinario() {
        System.out.println("\n>>> 1.B PROBANDO SUBCLASE ENVIOORDINARIO:");
        EnvioOrdinario e1 = new EnvioOrdinario("ORD-01", 5.0, 40.0, 4, true);
        verificar("[1.3a] Entrega en sucursal aplica 15% de descuento (85.0)",
                Math.abs(e1.calcularCosto() - 85.0) < 1e-9,
                "Obtenido: " + e1.calcularCosto());

        EnvioOrdinario e2 = new EnvioOrdinario("ORD-02", 5.0, 40.0, 0, false);
        verificar("[1.3b] diasEstimados <= 0 se ajusta a 1",
                e2.getDiasEstimados() == 1,
                "dias=" + e2.getDiasEstimados());
        verificar("[1.3c] Entrega a domicilio conserva costo completo (100.0)",
                Math.abs(e2.calcularCosto() - 100.0) < 1e-9,
                "Obtenido: " + e2.calcularCosto());
        verificar("[1.3d] toString() antepone [Ordinario]",
                e1.toString() != null && e1.toString().startsWith("[Ordinario]"),
                "Obtenido: " + e1.toString());
    }



    // -------------------------------------------------------------------------
    // DESCOMENTA probarEnvioExpress() AL COMPLETAR LA PARTE 1.4
    // -------------------------------------------------------------------------
    
    private static void probarEnvioExpress() {
        System.out.println("\n>>> 1.C PROBANDO SUBCLASE ENVIOEXPRESS:");
        EnvioExpress x1 = new EnvioExpress("EXP-01", 5.0, 40.0);
        verificar("[1.4a] Express sin seguro (5 kg, tarifa 40) == 150.0",
                Math.abs(x1.calcularCosto() - 150.0) < 1e-9,
                "Obtenido: " + x1.calcularCosto());

        boolean activadoX1 = x1.activarSeguroFragil(true);
        verificar("[1.4b] Paquete de 5 kg permite activar seguro (180.0)",
                activadoX1 && x1.isSeguroFragil() && Math.abs(x1.calcularCosto() - 180.0) < 1e-9,
                "activado=" + activadoX1 + ", costo=" + x1.calcularCosto());

        boolean desactivadoX1 = x1.activarSeguroFragil(false);
        verificar("[1.4c] Seguro puede desactivarse regresando a 150.0",
                desactivadoX1 && !x1.isSeguroFragil() && Math.abs(x1.calcularCosto() - 150.0) < 1e-9,
                "desactivado=" + desactivadoX1 + ", costo=" + x1.calcularCosto());

        EnvioExpress x2 = new EnvioExpress("EXP-02", 30.0, 40.0);
        boolean activadoX2 = x2.activarSeguroFragil(true);
        verificar("[1.4d] Paquete > 25 kg rechaza seguro (false) y conserva costo 450.0",
                !activadoX2 && !x2.isSeguroFragil() && Math.abs(x2.calcularCosto() - 450.0) < 1e-9,
                "activado=" + activadoX2 + ", costo=" + x2.calcularCosto());
        verificar("[1.4e] toString() antepone [Express]",
                x1.toString() != null && x1.toString().startsWith("[Express]"),
                "Obtenido: " + x1.toString());
    }


    private static void probarEnvioInternacional(){
        EnvioInternacional envioI=new EnvioInternacional("EI-01", 10.0, 150.0, "Brasil", 1000.0);
        verificar("[1.5a] El cálculo del costo con el cargo aduanal es 1270.0 ",
        Math.abs(envioI.calcularCosto() - 1270.0) < 1e-9,
        "Obtenido: " + envioI.calcularCosto());

        verificar("[1.5b] toString() antepone [Internacional]",
                envioI.toString() != null && envioI.toString().startsWith("[Internacional]"),
                "Obtenido: " + envioI.toString());

   }



    // -------------------------------------------------------------------------
    // DESCOMENTA probarCentroMensajeria() AL COMPLETAR LA PARTE 2
    // -------------------------------------------------------------------------
    /*
    private static void probarCentroMensajeria() {
        System.out.println("\n>>> 2. PROBANDO CENTROMENSAJERIA (POLIMORFISMO POR HERENCIA):");
        EnvioOrdinario e1 = new EnvioOrdinario("ORD-01", 5.0, 40.0, 4, true); // 85.0
        EnvioExpress x1 = new EnvioExpress("EXP-01", 5.0, 40.0);             // 150.0 (pendiente, <= 25 kg)
        EnvioExpress x2 = new EnvioExpress("EXP-02", 30.0, 40.0);            // 450.0 (pendiente, > 25 kg)
        Envio[] lote = { e1, x1, null, x2 };

        CentroMensajeria centro = new CentroMensajeria("Sucursal Centro", lote);
        verificar("[2.1] Total inicial del corte (ignorando null) == 685.0",
                Math.abs(centro.calcularTotalEnvios() - 685.0) < 1e-9,
                "Obtenido: " + centro.calcularTotalEnvios());

        int asegurados = centro.asegurarExpressPendientes();
        verificar("[2.2a] asegurarExpressPendientes() solo logra asegurar 1 envio (x1)",
                asegurados == 1,
                "Obtenido: " + asegurados);
        verificar("[2.2b] Nuevo total del corte tras asegurar x1 == 715.0",
                Math.abs(centro.calcularTotalEnvios() - 715.0) < 1e-9,
                "Obtenido: " + centro.calcularTotalEnvios());

        EnvioExpress xEntregado = new EnvioExpress("EXP-03", 5.0, 40.0);
        xEntregado.marcarEntregado();
        CentroMensajeria otroCorte = new CentroMensajeria("Sucursal Sur", new Envio[]{ xEntregado });
        verificar("[2.2c] EnvioExpress ya entregado no se asegura automaticamente (0)",
                otroCorte.asegurarExpressPendientes() == 0,
                "No debe asegurar envios ya entregados");
    }
    */

    // -------------------------------------------------------------------------
    // DESCOMENTA probarFlotaReparto() AL COMPLETAR LA PARTE 3.1 Y 3.2
    // -------------------------------------------------------------------------
    /*
    private static void probarFlotaReparto() {
        System.out.println("\n>>> 3. PROBANDO CLASE ABSTRACTA UNIDADREPARTO Y FLOTA:");
        CamionetaReparto cam = new CamionetaReparto("CAM-07", "Luis Mora");
        MotoReparto moto = new MotoReparto("MOT-03", "Ana Ruiz", 150);
        MotoReparto motoChica = new MotoReparto("MOT-04", "Pedro Paz", 20);

        // Experimento 3.3b: escribe abajo la instruccion de prueba con new UnidadReparto(...),
        // compila para observar el error reportado en README.md y dejala comentada:
        //

        verificar("[3.1a] CamionetaReparto 20.0 km == 200.0 y km <= 0 == 0.0",
                Math.abs(cam.calcularCostoRuta(20.0) - 200.0) < 1e-9
                        && Math.abs(cam.calcularCostoRuta(-5.0) - 0.0) < 1e-9,
                "20km=" + cam.calcularCostoRuta(20.0) + ", -5km=" + cam.calcularCostoRuta(-5.0));
        verificar("[3.1b] MotoReparto valida cilindrada minima (>= 50 -> 125)",
                motoChica.getCilindradaCc() == 125,
                "cilindrada=" + motoChica.getCilindradaCc());
        verificar("[3.1c] MotoReparto 10.0 km == 35.0 y 20.0 km (con bono) == 95.0",
                Math.abs(moto.calcularCostoRuta(10.0) - 35.0) < 1e-9
                        && Math.abs(moto.calcularCostoRuta(20.0) - 95.0) < 1e-9,
                "10km=" + moto.calcularCostoRuta(10.0) + ", 20km=" + moto.calcularCostoRuta(20.0));

        UnidadReparto[] flota = { cam, null, moto };
        double gastoTotal = UnidadReparto.calcularGastoFlota(flota, 20.0);
        verificar("[3.2] Gasto total de flota en 20.0 km (ignorando null) == 295.0",
                Math.abs(gastoTotal - 295.0) < 1e-9,
                "Obtenido: " + gastoTotal);
    }
    */

    // -------------------------------------------------------------------------
    // DESCOMENTA probarImprimibles() AL COMPLETAR LA PARTE 4.1
    // -------------------------------------------------------------------------
    /*
    private static void probarImprimibles() {
        System.out.println("\n>>> 4.1 PROBANDO INTERFAZ IMPRIMIBLE EN CENTROMENSAJERIA:");
        EnvioOrdinario e1 = new EnvioOrdinario("ORD-01", 5.0, 40.0, 4, true);
        EnvioExpress x1 = new EnvioExpress("EXP-01", 5.0, 40.0);
        CamionetaReparto cam = new CamionetaReparto("CAM-07", "Luis Mora");
        MotoReparto moto = new MotoReparto("MOT-03", "Ana Ruiz", 150);

        Imprimible[] elementos = { e1, x1, null, cam, moto };
        CentroMensajeria centro = new CentroMensajeria("Sucursal Norte", new Envio[0]);
        int impresas = centro.imprimirFichas(elementos);

        verificar("[4.1a] imprimirFichas() imprime y cuenta los 4 elementos no nulos",
                impresas == 4,
                "Obtenido: " + impresas);
        verificar("[4.1b] Fichas generadas por Envio y MotoReparto son validas",
                e1.generarFicha() != null && !e1.generarFicha().trim().isEmpty()
                        && x1.generarFicha() != null && !x1.generarFicha().trim().isEmpty()
                        && moto.generarFicha() != null && !moto.generarFicha().trim().isEmpty(),
                "Revisa implementar generarFicha() devolviendo texto no vacio");
    }
    */

    /**
     * Seccion reservada para tus propias pruebas (Partes 1.5, 2.2 y 4.2).
     * Reutiliza {@link #verificar(String, boolean, String)} para validar:
     * - Al menos 2 verificaciones para EnvioInternacional (1.5).
     * - Al menos 1 verificacion integrando EnvioInternacional en CentroMensajeria (2.2).
     * - Al menos 2 verificaciones para un arreglo Asegurable[] (4.2).
     */
    private static void probarExtensionesPropias() {
        System.out.println("\n>>> PRUEBAS PROPIAS (1.5 EnvioInternacional, 2.2 y 4.2 Asegurable):");
        System.out.println("  [Pendiente] Agrega aqui tus verificaciones usando verificar(...).");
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
