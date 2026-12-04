/**
 * Utilidad para analizar matrices bidimensionales de cargas semanales
 * despachadas por distintas rutas de reparto.
 *
 * @author [Tu Nombre]
 * @version 1.0
 */
public class AnalisisCarga {

    // CONSTRUCTORES Y METODOS
    // Requerimiento 1.1: 
    // Metodo que recibe un arreglo double[] y regresa su promedio aritmetico
    // (0.0 si el arreglo es null o esta vacio).

    public static double calcularPromedio(double[] cargas){
        double promedio=0.0;
        if(cargas!=null && cargas.length!=0){
            double suma=0.0;
            for(int i =0; i<cargas.length; i++){
                suma=suma+cargas[i];

        }

        promedio=suma/cargas.length;

        }

        return promedio;
    }

    // Requerimiento 1.2: 
    // Metodo que recibe una matriz double[][] y regresa un arreglo double[]
    // con el promedio de cada fila (o un arreglo vacio si es null).

    public static double[] calcularPromedioMatriz(double[][] matrix){
        double[] promedio_matrix = new double[0];
        
        
        if(matrix!=null && matrix.length!=0){
           promedio_matrix= new double[matrix.length];
           
            for(int i=0; i<matrix.length; i++){
                promedio_matrix[i]=calcularPromedio(matrix[i]);

            }


        }

      
        return promedio_matrix;
    }



    // Requerimiento 1.3: 
    // Metodo que recibe una matriz double[][] y un Dia, 
    // para regresar la suma de esa columna (0.0 si la matriz o
    // el dia son null, o si la columna esta fuera de rango).

    public static double totalDia(double[][] matrix, Dia dia) {
        double suma = 0.0;

        if (matrix != null && matrix.length != 0 && dia != null) {
            int col = dia.ordinal();

            for (int i = 0; i < matrix.length; i++) {
                if (matrix[i] != null && col < matrix[i].length) {
                    suma += matrix[i][col];
                }
            }
        }

        return suma;
    }

    // Requerimiento 1.4: 
    // Metodo que recibe una matriz double[][] y regresa el indice de la fila
    // con mayor carga semanal acumulada (-1 si es null o sin datos).

    public static int indiceCargaMayor(double[][] matrix){
        int indice = -1;
        double max=0.0;
        if (matrix != null && matrix.length != 0 ){
            for(int i=0; i<matrix.length; i++){
                double suma=0.0;
                for(int j=0; j<matrix[i].length; j++){
                    if(matrix!=null){
                        suma+=matrix[i][j];

                    }
                    
                }

                if(suma>max){
                    max=suma;
                    indice=i;

                }


            }
            
        }

        return indice;
        
    }
    
}
