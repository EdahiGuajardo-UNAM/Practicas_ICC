/**
 * Administra un conjunto de rutas de reparto construidas a partir de arreglos
 * paralelos de claves y destinos junto con una matriz de cargas diarias.
 *
 * @author César Edahi Guajardo Barreto
 * @version 1.0
 */
public class CentroDistribucion {

    private String nombre;
    private RutaReparto[] rutas;

    /**
     * Construye un nuevo centro de distribución inicializando su nombre y su arreglo de rutas
     *  Si alguno de los arreglos de datos es nulo, el arreglo de rutas se inicializa con longitud {@code 0}.
     *
     * @param nombre   Nombre  del centro de distribución.
     * @param claves   Arreglo con las claves únicas de cada ruta.
     * @param destinos Arreglo con los destinos correspondientes a cada ruta.
     * @param cargas   Matriz bidimensional donde cada fila contiene las cargas diarias de una ruta.
     */
    public CentroDistribucion(String nombre, String[] claves, String[] destinos, double[][] cargas) {
        if (nombre != null) {
            this.nombre = nombre;
        } else {
            this.nombre = "";
        }

        if (claves != null && destinos != null && cargas != null) {

            //Uso Math.min para saber el mínimo el espacio que necesito usar para apartar el espacio del array

            int numRutas = Math.min(claves.length, Math.min(destinos.length, cargas.length));
            this.rutas = new RutaReparto[numRutas];

            for (int i = 0; i < numRutas; i++) {
                this.rutas[i] = new RutaReparto(claves[i], destinos[i], cargas[i]);
            }

        } else {
            this.rutas = new RutaReparto[0];
        }
    }

    /**
     * Obtiene el nombre del centro de distribución.
     *
     * @return El nombre actual del centro.
     */
    public String getNombre() {
        return this.nombre;
    }

    /**
     * Actualiza el nombre del centro de distribución siempre que el valor recibido no sea nulo.
     *
     * @param nombre Nuevo nombre para el centro de distribución.
     */
    public void setNombre(String nombre) {
        if (nombre != null) {
            this.nombre = nombre;
        }
    }

    /**
     * Obtiene el arreglo completo de rutas administradas por el centro.
     *
     * @return El arreglo de objetos {@link RutaReparto}.
     */
    public RutaReparto[] getRutas() {
        return this.rutas;
    }

    /**
     * Obtiene la ruta ubicada en una posición específica del arreglo de rutas.
     *
     * @param indice Posición de la ruta dentro del arreglo.
     * @return El objeto {@link RutaReparto} en el índice indicado, o {@code null} si el arreglo
     *         es nulo o el índice está fuera de rango.
     */
    public RutaReparto getRuta(int indice) {
        if (this.rutas == null || indice < 0 || indice >= this.rutas.length) {
            return null;
        }
        return this.rutas[indice];
    }

    /**
     * Reemplaza el arreglo de rutas del centro de distribución siempre que el nuevo arreglo no sea nulo.
     *
     * @param rutas Nuevo arreglo de objetos {@link RutaReparto}.
     */
    public void setRutas(RutaReparto[] rutas) {
        if (rutas != null) {
            this.rutas = rutas;
        }
    }

    /**
     * Busca una ruta dentro del centro de distribución a partir de su clave.
     *
     * @param clave Clave de la ruta que se desea localizar.
     * @return El índice de la ruta en el arreglo si se encuentra, o {@code -1} si no existe
     *         o si la clave es nula.
     */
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

    /**
     * Calcula la suma total de las cargas despachadas en un día específico
     * considerando todas las rutas no nulas del centro.
     *
     * @param dia Día de la semana (enum {@link Dia}) a consultar.
     * @return La suma total de carga para el día indicado, o {@code 0.0} si el día
     *         o el arreglo de rutas son nulos.
     */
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

    /**
     * Determina la ruta con la mayor carga semanal acumulada dentro del centro de distribución.
     *
     * @return El objeto {@link RutaReparto} con mayor carga semanal, o {@code null} si no existen
     *         rutas válidas registradas.
     */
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

    /**
     * Calcula la carga semanal total de una ruta sumando todas sus cargas diarias.
     *
     * @param ruta Objeto {@link RutaReparto} cuya carga semanal se desea calcular.
     * @return La suma de las cargas diarias de la ruta, o {@code 0.0} si la ruta
     *         o su arreglo de cargas son nulos.
     */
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

    /**
     * Obtiene la cantidad total de espacios en el arreglo de rutas del centro.
     *
     * @return La longitud del arreglo {@code rutas}.
     */
    public int cantidadRutas() {
        return this.rutas.length;
    }

    /**
     * Genera un nuevo arreglo con las rutas válidas (no nulas) del centro,
     * ordenadas de mayor a menor según su carga semanal mediante el algoritmo Bubble Sort.
     *
     * @return Un nuevo arreglo {@link RutaReparto} ordenado descendentemente por carga semanal.
     */
    public RutaReparto[] ordenarRutas() {

        int contadorValidas = 0;
        //ESTE CICLO ES PARA ESTABLECER EL TAMAÑO DEL ARRAY DE RUTAS ORDENEADAS, DESCONTANDO DEL ORIGINAL LOS ELEMENTOS NULL
        for (int i = 0; i < this.rutas.length; i++) {
            if (this.rutas[i] != null) {
                contadorValidas++;
            }
        }

        RutaReparto[] rutasOrdenadas = new RutaReparto[contadorValidas];
        int indice = 0;
        //ESTE CICLO ES PARA COPIAR LOS ELEMENTOS NO NULL A EL ARRAY ORDENADO
        for (int i = 0; i < this.rutas.length; i++) {
            if (this.rutas[i] != null) {
                rutasOrdenadas[indice] = this.rutas[i];
                indice++;
            }

            //ESTE CICLO ORDENARÁ NUESTRO ARRAY POR CARGAS SEMANALES USANDO BUBBLE SORT
            //ciclo externo define cuantas pasadas se van a aplicar
            for (int k = 0; k < rutasOrdenadas.length; k++) {
                //ciclo interno compara vecinos y define cual recorre a la derecha
                for (int j = 0; j < rutasOrdenadas.length - 1 - k; j++) {
                    //Si la ruta de la izquierda (j) tiene menos carga que la de la derecha (j + 1) se intercambian.
                    if (cargaSemanal(rutasOrdenadas[j]) < cargaSemanal(rutasOrdenadas[j + 1])) {
                        RutaReparto temp = rutasOrdenadas[j];
                        rutasOrdenadas[j] = rutasOrdenadas[j + 1];
                        rutasOrdenadas[j + 1] = temp;
                    }
                }
            }
        }
        return rutasOrdenadas;
    }

    /**
     * Construye una representación en cadena con la clave y el destino de cada ruta no nula
     * contenida en el arreglo proporcionado.
     *
     * @param rutas Arreglo de objetos {@link RutaReparto} que se desea formatear como texto.
     * @return Una cadena con el listado de rutas (clave y destino) separadas por saltos de línea,
     *         o {@code "No hay rutas disponibles."} si el arreglo es nulo o está vacío.
     */
    public String rutasToString(RutaReparto[] rutas) {
        if (rutas == null || rutas.length == 0) {
            return "No hay rutas disponibles.";
        }

        String resultado = "";

        for (int i = 0; i < rutas.length; i++) {
            if (rutas[i] != null) {
                resultado += rutas[i].getClave()
                        + " (" + rutas[i].getDestino() + ")";
                resultado += "\n";
            }
        }

        return resultado;
    }
}