/**
 * Modela una ruta de reparto encapsulando su clave, ciudad destino y un arreglo
 * con las cargas diarias registradas en kilogramos.
 *
 * @author César Edahi Guajardo Barreto
 * @version 1.0
 */
public class RutaReparto {

    private String clave;
    private String destino;
    private double[] cargas;

    /**
     * Construye una nueva ruta de reparto con su clave identificadora, ciudad destino
     * y el arreglo de cargas diarias.
     *
     * @param clave   Clave única que identifica a la ruta.
     * @param destino Nombre de la ciudad o zona de destino.
     * @param cargas  Arreglo con las cargas diarias registradas en kilogramos.
     */
    public RutaReparto(String clave, String destino, double[] cargas) {
        this.clave = clave;
        this.destino = destino;
        this.cargas = cargas;
    }

    /**
     * Obtiene la clave identificadora de la ruta.
     *
     * @return La clave actual de la ruta.
     */
    public String getClave() {
        return this.clave;
    }

    /**
     * Actualiza la clave identificadora de la ruta siempre que el valor recibido no sea nulo.
     *
     * @param clave Nueva clave para la ruta.
     */
    public void setClave(String clave) {
        if (clave != null) {
            this.clave = clave;
        }
    }

    /**
     * Obtiene la ciudad o zona de destino de la ruta.
     *
     * @return El destino actual de la ruta.
     */
    public String getDestino() {
        return this.destino;
    }

    /**
     * Actualiza el destino de la ruta siempre que el valor recibido no sea nulo.
     *
     * @param destino Nuevo destino para la ruta.
     */
    public void setDestino(String destino) {
        if (destino != null) {
            this.destino = destino;
        }
    }

    /**
     * Obtiene el arreglo de cargas diarias de la ruta.
     *
     * @return El arreglo {@code double[]} con las cargas en kilogramos.
     */
    public double[] getCargas() {
        return this.cargas;
    }

    /**
     * Actualiza el arreglo de cargas diarias siempre que no sea nulo y contenga al menos un elemento.
     *
     * @param cargas Nuevo arreglo de cargas diarias en kilogramos.
     */
    public void setCargas(double[] cargas) {
        if (cargas != null && cargas.length > 0) {
            this.cargas = cargas;
        }
    }

    /**
     * Calcula la suma total de todas las cargas diarias registradas en la ruta.
     *
     * @return La carga acumulada total en kilogramos.
     */
    public double sumaCargas() {
        double suma = 0.0;
        for (int i = 0; i < cargas.length; i++) {
            suma += cargas[i];
        }

        return suma;
    }

    //Método auxiliar

    /**
     * Obtiene el peso de la carga registrada en un día específico de la semana.
     *
     * @param dia Día de la semana (enum {@link Dia}) cuya carga se desea consultar.
     * @return El peso en kilogramos correspondiente al día indicado, o {@code 0.0}
     *         si el día o el arreglo de cargas son nulos.
     */
    public double pesoDia(Dia dia) {
        if (dia == null || this.cargas == null) {
            return 0.0;
        }

        int indice = dia.ordinal();

        return this.cargas[indice];
    }

    /**
     * Calcula el promedio diario de las cargas registradas en la ruta utilizando
     * {@link AnalisisCarga#calcularPromedio(double[])}.
     *
     * @return El promedio aritmético de las cargas de la ruta.
     */
    public double promedioCargas() {
        return AnalisisCarga.calcularPromedio(this.cargas);
    }

    /**
     * Devuelve una representación en cadena de la ruta con su clave, destino y carga total.
     *
     * @return Cadena formateada con los datos principales de la ruta.
     */
    @Override
    public String toString() {
        return this.clave + ", " + "destino: " + this.destino + ", " + "total carga: " + sumaCargas();
    }
}