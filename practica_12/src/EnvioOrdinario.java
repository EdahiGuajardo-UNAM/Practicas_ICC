/**
 * Modela un envío ordinario que extiende de {@link Envio}, incorporando
 * un plazo estimado de entrega en días y la opción de entrega en sucursal
 * con descuento aplicable.
 *
 * @author César Edahi Guajardo Barreto
 * @version 1.0
 */
public class EnvioOrdinario extends Envio {

    private int diasEstimados;
    private boolean entregaEnSucursal;

    /**
     * Construye un nuevo envío ordinario con sus datos base, plazo estimado
     * y modalidad de entrega.
     *
     * @param codigo            Código identificador del envío.
     * @param pesoKg            Peso del paquete en kilogramos.
     * @param tarifaBase        Tarifa base del envío.
     * @param diasEstimados     Plazo estimado de entrega en días; debe ser mayor o igual a 1
     *                          (por defecto {@code 1}).
     * @param entregaEnSucursal {@code true} si el paquete se recoge en sucursal;
     *                          {@code false} si es entrega a domicilio.
     */
    public EnvioOrdinario(String codigo, double pesoKg, double tarifaBase,
                          int diasEstimados, boolean entregaEnSucursal) {
        super(codigo, pesoKg, tarifaBase);

        if (diasEstimados >= 1) {
            this.diasEstimados = diasEstimados;
        } else {
            this.diasEstimados = 1;
        }

        this.entregaEnSucursal = entregaEnSucursal;
    }

    /**
     * Obtiene el plazo estimado de entrega en días.
     *
     * @return El número de días estimados para la entrega.
     */
    public int getDiasEstimados() {
        return this.diasEstimados;
    }

    /**
     * Actualiza el plazo estimado de entrega en días.
     * Si el valor proporcionado es menor a 1, se asigna {@code 1} por defecto.
     *
     * @param diasEstimados Nuevo plazo estimado en días.
     */
    public void setDiasEstimados(int diasEstimados) {
        if (diasEstimados >= 1) {
            this.diasEstimados = diasEstimados;
        } else {
            this.diasEstimados = 1;
        }
    }

    /**
     * Indica si el envío está configurado para entrega en sucursal.
     *
     * @return {@code true} si se entrega en sucursal; {@code false} en caso contrario.
     */
    public boolean getEntregaSucursal() {
        return this.entregaEnSucursal;
    }

    /**
     * Modifica la modalidad de entrega en sucursal del envío.
     *
     * @param entregaEnSucursal {@code true} para entrega en sucursal;
     *                          {@code false} para entrega a domicilio.
     */
    public void setEntregaSucursal(boolean entregaEnSucursal) {
        this.entregaEnSucursal = entregaEnSucursal;
    }

    /**
     * Calcula el costo total del envío ordinario.
     * Aplica un descuento del 15 % sobre el costo base calculado en {@link Envio}
     * si el envío se entrega en sucursal; de lo contrario, conserva el costo base.
     *
     * @return El costo total del envío ordinario.
     */
    @Override
    public double calcularCosto() {
        if (entregaEnSucursal) {
            double descuento = super.calcularCosto() * 0.15;
            double precioDescontado = super.calcularCosto() - descuento;
            return precioDescontado;
        } else {
            return super.calcularCosto();
        }
    }

    /**
     * Devuelve una representación en cadena de texto del envío ordinario,
     * anteponiendo la etiqueta {@code [Ordinario]} a los datos principales del envío.
     *
     * @return Cadena con el tipo de envío, código, peso, tarifa base y estado de entrega.
     */
    @Override
    public String toString() {
        return "[Ordinario] Envio [codigo=" + getCodigo()
                + ", pesoKg=" + getPesoKg()
                + ", tarifaBase=" + getTarifaBase()
                + ", entregado=" + isEntregado() + "]";
    }
}