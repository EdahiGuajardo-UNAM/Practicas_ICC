/**
 * Modela una ruta de reparto encapsulando su clave, ciudad destino y un arreglo
 * con las cargas diarias registradas en kilogramos.
 *
 * @author [Tu Nombre]
 * @version 1.0
 */
public class RutaReparto {

    // ATRIBUTOS
    // Declara aqui los atributos necesarios
    private String clave;
    private String destino;
    private double[] cargas;

    

    // CONSTRUCTORES Y METODOS
    // Requerimiento 2.1: 
    // Constructor que recibe clave, destino y arreglo double[] de cargas,
    // Agrega los metodos de consulta para los atributos 

    public RutaReparto(String clave,  String destino, double[] cargas){

        this.clave=clave;
        this.destino=destino;
        this.cargas=cargas;
    }


    public String getClave(){
        return this.clave;

    }

    public void setClave(String clave){
        if(clave!=null){
            this.clave=clave;

        }
        

    }


    public String getDestino(){
        
        return this.destino;

    }

    public void setDestino(String destino){
        if(destino!=null ){
            this.destino=destino;

        }
        

    }

    public double[] getCargas(){
        return this.cargas;
    }

    public void setCargas(double[] cargas){
        if(cargas!=null && cargas.length>0){
            this.cargas=cargas;

        }
        
    }


    // Requerimiento 2.2: 
    // Metodo que regresa la carga total semanal de la ruta y metodo que
    // regresa su promedio diario reutilizando AnalisisCarga.

    public double sumaCargas(){
        double suma=0.0;
        for(int i=0;i<cargas.length;i++){
          suma+=cargas[i];
          
        }

        return suma;
    }

    //Método auxiliar

    public double pesoDia(Dia dia){
        if(dia==null || this.cargas==null){
            return 0.0;
        }

        int indice=dia.ordinal();

        return this.cargas[indice];
      

    }


    public double promedioCargas(){
       return AnalisisCarga.calcularPromedio(this.cargas);
    }


    // Requerimiento 2.3: 
    // Metodo para generar una cadena (String) que incluya clave, destino y total
    // semanal (por ejemplo: "Ruta-0, destino: Monterrey, total carga: 62.0").

    public String toString(){
        return this.clave + ", " + "destino: " + this.destino + ", "+ "total carga: " + sumaCargas();
    }


}

