/**
 * Modela una camioneta de reparto utilizada en la etapa inicial de operaciones
 * de la empresa.
 *
 * @author ICC 2027-1 - Facultad de Ciencias, UNAM
 * @version 1.0
 */
public class CamionetaReparto implements Imprimible {

    /*
     *Esta clase sirve como referencia para la implementacion de Imprimible
     * (deberas eliminar aqui los atributos y metodos duplicados una vez que
     * herede de UnidadReparto, asi como agregar Asegurable)
     */

    private String claveUnidad;
    private String conductor;

    /**
     * Construye una camioneta de reparto validando sus datos basicos.
     *
     * @param claveUnidad Identificador de la unidad.
     * @param conductor Nombre del conductor asignado.
     */
    public CamionetaReparto(String claveUnidad, String conductor) {
        this.claveUnidad = (claveUnidad != null && !claveUnidad.trim().isEmpty())
                ? claveUnidad : "SIN-CLAVE";
        this.conductor = (conductor != null && !conductor.trim().isEmpty())
                ? conductor : "Sin asignar";
    }

    /**
     * Devuelve la clave identificadora de la camioneta.
     *
     * @return Clave de unidad.
     */
    public String getClaveUnidad() {
        return this.claveUnidad;
    }

    /**
     * Devuelve el nombre del conductor asignado.
     *
     * @return Nombre del conductor.
     */
    public String getConductor() {
        return this.conductor;
    }

    /**
     * Calcula el gasto operativo de recorrer una ruta con esta camioneta:
     * cuota fija de mantenimiento ($80.0) mas $6.0 por kilometro recorrido.
     *
     * @param km Distancia recorrida en kilometros.
     * @return Gasto operativo calculado, o {@code 0.0} si {@code km <= 0}.
     */
    public double calcularCostoRuta(double km) {
        if (km <= 0) {
            return 0.0;
        }
        return 80.0 + (km * 6.0);
    }

    /**
     * Genera la ficha de salida de la camioneta para impresion.
     *
     * @return Cadena con la ficha de la camioneta.
     */
    @Override
    public String generarFicha() {
        return "[FICHA UNIDAD] Camioneta " + this.claveUnidad
                + " | Conductor: " + this.conductor;
    }

    /**
     * Devuelve la representacion textual de la camioneta.
     *
     * @return Descripcion de la unidad.
     */
    @Override
    public String toString() {
        return "CamionetaReparto{clave=" + this.claveUnidad
                + ", conductor=" + this.conductor + "}";
    }
}
