/**
 * Modela un envío internacional que extiende de {@link Envio}, incorporando
 * el país de destino y un cargo aduanal aplicable al costo total del envío.
 *
 * @author César Edahi Guajardo Barreto
 * @version 1.0
 */
public class EnvioInternacional extends Envio {

    private String paisDestino;
    private double cargoAduanal;

    /**
     * Construye un nuevo envío internacional con destino y cargo aduanal.
     * Aplica valores por defecto si algún parámetro no cumple con las restricciones.
     *
     * @param codigo       Código identificador del envío.
     * @param pesoKg       Peso del paquete en kilogramos.
     * @param tarifaBase   Tarifa base del envío.
     * @param paisDestino  País de destino del envío; si es nulo o está vacío,
     *                     se asigna {@code "SIN-DESTINO"}.
     * @param cargoAduanal Cargo por gestión aduanal; debe ser mayor o igual a 0
     *                     (por defecto {@code 0.0}).
     */
    public EnvioInternacional(String codigo, double pesoKg, double tarifaBase,
                              String paisDestino, double cargoAduanal) {
        super(codigo, pesoKg, tarifaBase);

        if (paisDestino != null && !paisDestino.trim().isEmpty()) {
            this.paisDestino = paisDestino;
        } else {
            this.paisDestino = "SIN-DESTINO";
        }

        if (cargoAduanal >= 0) {
            this.cargoAduanal = cargoAduanal;
        } else {
            this.cargoAduanal = 0.0;
        }
    }

    /**
     * Obtiene el país de destino del envío internacional.
     *
     * @return El nombre del país de destino.
     */
    public String getPaisDestino() {
        return this.paisDestino;
    }

    /**
     * Obtiene el monto del cargo aduanal aplicado al envío.
     *
     * @return El cargo aduanal monetario.
     */
    public double getCargoAduanal() {
        return this.cargoAduanal;
    }

    /**
     * Calcula el costo total del envío internacional sumando el cargo aduanal
     * al costo base calculado en {@link Envio}.
     *
     * @return El costo total del envío internacional.
     */
    @Override
    public double calcularCosto() {
        return super.calcularCosto() + this.cargoAduanal;
    }

    /**
     * Devuelve una representación en cadena de texto del envío internacional,
     * anteponiendo la etiqueta {@code [Internacional]} a los datos principales del envío.
     *
     * @return Cadena con el tipo de envío, código, peso, tarifa base y estado de entrega.
     */
    @Override
    public String toString() {
        return "[Internacional] Envio [codigo=" + getCodigo()
                + ", pesoKg=" + getPesoKg()
                + ", tarifaBase=" + getTarifaBase()
                + ", entregado=" + isEntregado() + "]";
    }
}