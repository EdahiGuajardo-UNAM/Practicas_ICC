/**
 * Modela una sucursal del centro de mensajeria que administra un conjunto de
 * envios registrados e imprime fichas de resumen.
 *
 * @author [Tu Nombre]
 * @version 1.0
 */
public class CentroMensajeria {

    // ATRIBUTOS
    // Declara aqui los atributos mostrados en el diagrama de clases.
    private String nombreSucursal;
    private Envio[] envios;

   public CentroMensajeria(String nombreSucursal, Envios[] envios){

        if(nombreSucursal!=null && !nombreSucursal.trim().isEmpty()){
            this.nombreSucursal=nombreSucursal;


        }else{
            this.nombreSucursal="SIN-SUCURSAL";
            
        }

        if(envios!=null){
            this.envios=envios;

        }else{
            this.envios=New Envio[0];
        }
        

    }


    // CONSTRUCTORES Y METODOS
    // Requerimiento 2.1:
    // - Constructor CentroMensajeria(String nombreSucursal, Envio[] envios).
    // - calcularTotalEnvios() sumando el costo de todos los envios no nulos.



    // Requerimiento 2.2:
    // - asegurarExpressPendientes() activando el seguro fragil en los envios
    //   urgentes pendientes que cumplan la politica de peso y devolviendo el total
    //   asegurado.

    // Requerimiento 4.1:
    // - imprimirFichas(Imprimible[] elementos) mostrando la sucursal, imprimiendo
    //   la ficha de cada elemento no nulo y devolviendo cuantas fichas se imprimieron.
}
