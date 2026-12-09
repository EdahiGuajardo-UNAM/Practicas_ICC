/**
 * Programa de consola para procesar pesos diarios recibidos por linea de comandos.
 *
 * @author [Tu Nombre]
 * @version 1.0
 */
public class ReporteCentro {

    /**
     * Punto de entrada por linea de comandos.
     *
     * @param args Argumentos esperados: {@code <nombreCentro> <peso1> [peso2 ...]}.
     */
    public static void main(String[] args) {
        // Requerimiento 3.1: 
        // Validar que args tenga al menos 2 elementos; si no, imprimir un
        // mensaje claro de uso.
        if(args.length<2){
            System.out.println("Favor de incluir al menos el nombre del centro y un registro");
        }else{

            double[] cargasReporte= new double[args.length-1];
            

            for(int i=1; i<args.length; i++){
                cargasReporte[i-1]=Double.parseDouble(args[i]);

            }

            double cargaTotal=0.0;

            for(int i=0; i<cargasReporte.length; i++){
                cargaTotal+=cargasReporte[i];

            }
                  // Requerimiento 3.2: 
                // Tomar args[0] como nombre del centro, convertir los parametros 
                // restantes (desde args[1]) a un double[], reutilizar el
                // metodo de promedio de AnalisisCarga e imprimir centro, dias, carga
                // total y promedio diario.


            System.out.println(args[0]+":" + " Promedio: " + AnalisisCarga.calcularPromedio(cargasReporte) + " Total:" + cargaTotal);


        }

  
    }
}
