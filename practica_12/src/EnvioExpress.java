/**
 * Modela un envio urgente con despacho prioritario y seguro opcional para
 * contenido fragil.
 *
 * @author [Tu Nombre]
 * @version 1.0
 */
public class EnvioExpress extends Envio{

    // ATRIBUTOS
    // Declara aqui el atributo especifico indicado en el diagrama.
    private boolean seguroFragil;

    public EnvioExpress(String codigo, double pesoKg, double tarifaBase) {
    super(codigo, pesoKg, tarifaBase);



    }

    public boolean activarSeguroFragil(boolean activar) {
        if (activar) {
            if (getPesoKg() <= 25.0) {
                this.seguroFragil = true;
                return true;
            }
            return false;
        } else {
            this.seguroFragil = false;
            return true;
        }
    }

    public boolean isSeguroFragil(){
        return this.seguroFragil;
    }




    @Override
    public double calcularCosto(){
        if(this.seguroFragil){
            return super.calcularCosto()+80.0;
        }else{
            return super.calcularCosto()+50.0;

        }
    }

    @Override
    public String toString() {
        return "[Express] Envio [codigo=" + getCodigo()
                + ", pesoKg=" + getPesoKg()
                + ", tarifaBase=" + getTarifaBase()
                + ", entregado=" + isEntregado() + "]";
    }



}




    // Requerimiento 4.2:
    // - Implementar Asegurable con calcularMontoCobertura() (5000.0 o 0.0).
