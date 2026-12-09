/**
 * Programa de consola para procesar pesos diarios recibidos por línea de comandos.
 *
 * @author César Edahi Guajardo Barreto
 * @version 1.0
 */
public class ReporteCentro {

    /**
     * Punto de entrada por línea de comandos.
     * Procesa el nombre de un centro de distribución y una lista de pesos diarios para
     * calcular e imprimir su promedio y su carga total acumulada.
     *
     * @param args Argumentos esperados: {@code <nombreCentro> <peso1> [peso2 ...]}.
     */
    public static void main(String[] args) {

        if (args.length < 2) {
            System.out.println("Favor de incluir al menos el nombre del centro y un registro");
        } else {

            double[] cargasReporte = new double[args.length - 1];

            for (int i = 1; i < args.length; i++) {
                cargasReporte[i - 1] = Double.parseDouble(args[i]);
            }

            double cargaTotal = 0.0;

            for (int i = 0; i < cargasReporte.length; i++) {
                cargaTotal += cargasReporte[i];
            }

            System.out.println(args[0] + ":" + " Promedio: " + AnalisisCarga.calcularPromedio(cargasReporte) + " Total:" + cargaTotal);
        }
    }
}