/**
 * Administra un conjunto de rutas de reparto construidas a partir de arreglos
 * paralelos de claves y destinos junto con una matriz de cargas diarias.
 *
 * @author [Tu Nombre]
 * @version 1.0
 */
public class CentroDistribucion {

        // ATRIBUTOS
        // Declara aqui los atributos necesarios para representar 
        // al centro y sus rutas.
        private String nombre;
        private RutaReparto[] rutas;
    

        // CONSTRUCTORES Y METODOS
        // Requerimiento 2.4: 
        // Constructor que recibe el nombre del centro, el arreglo de claves,
        // el arreglo de destinos y la matriz de cargas, 
        // y construye cada ruta considerando los mismos indices; 
        // Agrega los metodos de consutla para los atributos de tu clase


        public CentroDistribucion(String nombre, String[] claves, String[] destinos, double[][] cargas){
            if(nombre!=null){
                this.nombre=nombre;
            }else{
                this.nombre="";
            }


            if(claves!=null&&destinos!=null&&cargas!=null){

                //Uso Math.min para saber el mínimo el espacio que necesito usar para apartar el espacio del array

                int numRutas= Math.min(claves.length, Math.min(destinos.length, cargas.length));
                this.rutas=new RutaReparto[numRutas];

                for(int i=0; i<numRutas; i++){
                    this.rutas[i]=new RutaReparto(claves[i], destinos[i],cargas[i]);

                }


            }else{
                this.rutas=new RutaReparto[0];

            }



    
        }


        public String getNombre() {
            return this.nombre;
        }

        public void setNombre(String nombre) {
            if (nombre != null ) {
                this.nombre = nombre;
            }
        }

        public RutaReparto[] getRutas() {

            return this.rutas;
            
        }

        public RutaReparto getRuta(int indice) {
            if (this.rutas == null || indice < 0 || indice >= this.rutas.length) {
                return null;
            }
            return this.rutas[indice];
        }

        public void setRutas(RutaReparto[] rutas) {
            if (rutas != null) {
                this.rutas = rutas;
            }
        }

        // Requerimiento 2.5: 
        // Metodo que recibe una clave (String), busca la ruta correspondiente
        // y regresa su indice (o -1 si no existe).

        public int buscarRuta(String clave) {
            if (clave != null && this.rutas != null) {
                for (int i = 0; i < this.rutas.length; i++) {
                    if (this.rutas[i] != null && clave.equals(this.rutas[i].getClave())) {
                        return i;
                    }
                }
            }
            return -1;
        }


    // Requerimiento 2.6: 
        // Metodo que recibe un Dia y regresa la suma de ese dia en todas las rutas,
        // y metodo que regresa el objeto RutaReparto con mayor carga semanal.
        public double sumaRutasDia(Dia dia) {
            double suma = 0.0;

            if (dia == null || this.rutas == null) {
                return 0.0;
            }

            for (int i = 0; i < this.rutas.length; i++) {
                if (this.rutas[i] != null) {
                    suma += this.rutas[i].pesoDia(dia);
                }
            }

            return suma;
        
        }




        public RutaReparto mayorCarga() {
            RutaReparto mayor = null;

            if (this.rutas != null) {
                double sumaMayor = -1.0;

                for (int i = 0; i < this.rutas.length; i++) {
                    if (this.rutas[i] != null) {
                        double sumaActual = cargaSemanal(this.rutas[i]);

                        if (sumaActual > sumaMayor) {
                            sumaMayor = sumaActual;
                            mayor = this.rutas[i];
                        }
                    }
                }
            }

            return mayor;
        }



    public double cargaSemanal(RutaReparto ruta) {
        if (ruta == null || ruta.getCargas() == null) {
            return 0.0;
        }

        double suma = 0.0;
        double[] cargas = ruta.getCargas();

        for (int i = 0; i < cargas.length; i++) {
            suma += cargas[i];
        }

        return suma;
    }


    public int cantidadRutas(){
        return this.rutas.length;
    }



        // Requerimiento 4.1: 
        // (Reto) Metodo sin parametros que regresa un nuevo arreglo RutaReparto[]
        // ordenado de mayor a menor carga semanal 




    public RutaReparto[] ordenarRutas(){
        
        int contadorValidas=0;
        //ESTE CICLO ES PARA ESTABLECER EL TAMAÑO DEL ARRAY DE RUTAS ORDENEADAS, DESCONTANDO DEL ORIGINAL LOS ELEMENTOS NULL
        for(int i=0; i<this.rutas.length;i++){
            if(this.rutas[i]!=null){
                contadorValidas++;
            }

        }

        RutaReparto[] rutasOrdenadas = new RutaReparto[contadorValidas];
        int indice = 0;
        //ESTE CICLO ES PARA COPIAR LOS ELEMENTOS NO NULL A EL ARRAY ORDENADO
        for(int i=0; i<this.rutas.length;i++){
                if(this.rutas[i]!=null){
                    rutasOrdenadas[indice]=this.rutas[i];
                    indice++;

                }

                //ESTE CICLO ORDENARÁ NUESTRO ARRAY POR CARGAS SEMANALES USANDO BUBBLE SORT
                //ciclo externo define cuantas pasadas se van a aplicar
                for(int k=0; k<rutasOrdenadas.length; k++){
                    //ciclo interno compara vecinos y define cual recorre a la derecha
                    for(int j=0; j<rutasOrdenadas.length-1-k;j++){
                        //Si la ruta de la izquierda (j) tiene menos carga que la de la derecha (j + 1) se intercambian.
                        if(cargaSemanal(rutasOrdenadas[j])<cargaSemanal(rutasOrdenadas[j+1])){
                            RutaReparto temp = rutasOrdenadas[j];
                            rutasOrdenadas[j] = rutasOrdenadas[j + 1];
                            rutasOrdenadas[j + 1] = temp;

                        }
                    }

                
            }

            
        }
        return rutasOrdenadas;

    }

    public String rutasToString(RutaReparto[] rutas) {
        if (rutas == null || rutas.length == 0) {
            return "No hay rutas disponibles.";
        }

        String resultado = "";

        for (int i = 0; i < rutas.length; i++) {
            if (rutas[i] != null) {

                resultado +=  rutas[i].getClave()
                + " (" + rutas[i].getDestino() + ")";
                resultado +=  "\n";
            }
        }

        return resultado;
    }



 
}







    

