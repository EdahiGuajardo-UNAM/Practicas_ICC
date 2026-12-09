/**
 * Utilidad para analizar matrices bidimensionales de cargas semanales
 * despachadas por distintas rutas de reparto.
 *
 * @author César Edahi Guajardo Barreto
 * @version 1.0
 */
public class AnalisisCarga {

    /**
     * Calcula el promedio aritmético de los valores contenidos en un arreglo de cargas.
     *
     * @param cargas Arreglo unidimensional con las cargas diarias de una ruta.
     * @return El promedio de las cargas, o {@code 0.0} si el arreglo es nulo o está vacío.
     */
    public static double calcularPromedio(double[] cargas) {
        double promedio = 0.0;
        if (cargas != null && cargas.length != 0) {
            double suma = 0.0;
            for (int i = 0; i < cargas.length; i++) {
                suma = suma + cargas[i];
            }
            promedio = suma / cargas.length;
        }
        return promedio;
    }

    /**
     * Calcula el promedio semanal de cada ruta representada como fila en una matriz de cargas.
     *
     * @param matrix Matriz bidimensional donde cada fila representa una ruta y cada columna un día.
     * @return Un arreglo con el promedio correspondiente a cada fila, o un arreglo de longitud {@code 0}
     *         si la matriz es nula o está vacía.
     */
    public static double[] calcularPromedioMatriz(double[][] matrix) {
        double[] promedio_matrix = new double[0];

        if (matrix != null && matrix.length != 0) {
            promedio_matrix = new double[matrix.length];

            for (int i = 0; i < matrix.length; i++) {
                promedio_matrix[i] = calcularPromedio(matrix[i]);
            }
        }

        return promedio_matrix;
    }

    /**
     * Calcula la suma total de las cargas en un día específico de la semana
     * 
     *
     * @param matrix Matriz bidimensional de cargas diarias por ruta.
     * @param dia    Día de la semana (enum {@link Dia}) cuya columna se desea sumar.
     * @return La suma de las cargas registradas para el día indicado, o {@code 0.0} si la matriz
     *         o el día son nulos, o si la matriz está vacía.
     */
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

    /**
     * Determina el índice de la fila (ruta) cuya suma total de cargas semanales es la mayor.
     *
     * @param matrix Matriz bidimensional de cargas diarias por ruta.
     * @return El índice de la fila con mayor carga acumulada, o {@code -1} si la matriz es nula,
     *         está vacía o ninguna fila supera {@code 0.0}.
     */
    public static int indiceCargaMayor(double[][] matrix) {
        int indice = -1;
        double max = 0.0;
        if (matrix != null && matrix.length != 0) {
            for (int i = 0; i < matrix.length; i++) {
                double suma = 0.0;
                for (int j = 0; j < matrix[i].length; j++) {
                    if (matrix != null) {
                        suma += matrix[i][j];
                    }
                }

                if (suma > max) {
                    max = suma;
                    indice = i;
                }
            }
        }

        return indice;
    }
}