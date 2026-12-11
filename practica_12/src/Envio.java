/**
 * Modela un envío postal base dentro del sistema de mensajería.
 * Gestiona el código identificador, el peso, la tarifa base, el estado de entrega
 * y el cálculo del costo estándar del envío.
 *
 * @author [Cesar Edahi Guajardo
 * @version 1.0
 */
public class Envio {

    private String codigo;
    private double pesoKg;
    private double tarifaBase;
    private boolean entregado;

    /**
     * Construye un nuevo envío con los datos proporcionados y estado inicial no entregado.
     * Aplica valores por defecto si algún parámetro no cumple con las restricciones.
     *
     * @param codigo     Código identificador del envío; si es nulo o está vacío, se asigna {@code "SIN-CODIGO"}.
     * @param pesoKg     Peso del paquete en kilogramos; debe ser mayor a 0 (por defecto {@code 1.0}).
     * @param tarifaBase Tarifa base del envío; debe ser mayor o igual a 0 (por defecto {@code 0.0}).
     */
    public Envio(String codigo, double pesoKg, double tarifaBase) {
        if (codigo != null && !codigo.trim().isEmpty()) {
            this.codigo = codigo;
        } else {
            this.codigo = "SIN-CODIGO";
        }

        if (pesoKg > 0) {
            this.pesoKg = pesoKg;
        } else {
            this.pesoKg = 1.0;
        }

        if (tarifaBase >= 0) {
            this.tarifaBase = tarifaBase;
        } else {
            this.tarifaBase = 0.0;
        }

        this.entregado = false;
    }

    /**
     * Obtiene el código identificador del envío.
     *
     * @return El código del envío.
     */
    public String getCodigo() {
        return this.codigo;
    }

    /**
     * Obtiene el peso del envío en kilogramos.
     *
     * @return El peso en kilogramos.
     */
    public double getPesoKg() {
        return this.pesoKg;
    }

    /**
     * Obtiene la tarifa base del envío.
     *
     * @return La tarifa base monetaria.
     */
    public double getTarifaBase() {
        return this.tarifaBase;
    }

    /**
     * Indica si el envío ya fue marcado como entregado.
     *
     * @return {@code true} si el envío fue entregado; {@code false} en caso contrario.
     */
    public boolean isEntregado() {
        return this.entregado;
    }

    /**
     * Marca el envío como entregado si aún se encontraba pendiente.
     *
     * @return {@code true} si el estado cambió a entregado en esta llamada;
     *         {@code false} si el envío ya había sido entregado previamente.
     */
    public boolean marcarEntregado() {
        if (!this.entregado) {
            this.entregado = true;
            return true;
        }
        return false;
    }

    /**
     * Calcula el costo total del envío sumando la tarifa base más un cargo
     * de 12.0 por cada kilogramo de peso.
     *
     * @return El costo total calculado del envío.
     */
    public double calcularCosto() {
        return this.tarifaBase + (this.pesoKg * 12.0);
    }

    /**
     * Devuelve una representación en cadena de texto con los datos principales del envío.
     *
     * @return Cadena con el código, peso, tarifa base y estado de entrega.
     */
    @Override
    public String toString() {
        return "Envio [codigo=" + this.codigo
                + ", pesoKg=" + this.pesoKg
                + ", tarifaBase=" + this.tarifaBase
                + ", entregado=" + this.entregado + "]";
    }
}