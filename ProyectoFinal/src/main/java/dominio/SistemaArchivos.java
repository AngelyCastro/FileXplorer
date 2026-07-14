/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dominio;

import estructuras.Cola;
import estructuras.ListaEnlazada;
import estructuras.Nodo;
import estructuras.Pila;

/*
 * Clase central del sistema de archivos.
 * Administra el arbol N-ario de directorios, el historial de navegacion
 * (dos pilas propias), la cola de operaciones por lote, y los algoritmos
 * de busqueda (DFS y BFS) y ordenamiento (MergeSort y QuickSort).
 * No utiliza ninguna clase de java.util.
 *
 * @author Angely Castro Urena, Valeria Sanchez Roldan, Amanda Bolanos Alfaro
 */
public class SistemaArchivos {
    private Carpeta raiz;
    private Carpeta directorioActual;

    //Pila para el historial "atras" (back).
    private Pila<Carpeta> pilaAtras;

    //Pila para el historial "adelante" (forward).
    private Pila<Carpeta> pilaAdelante;

    //Cola de operaciones pendientes de ejecucion por lote
    private Cola<String> colaOperaciones;

    //Constructor: inicializa el sistema con una carpeta raiz llamada "raiz".
     
    public SistemaArchivos() {
        this.raiz = new Carpeta("raiz");
        this.directorioActual = raiz;
        this.pilaAtras = new Pila<>();
        this.pilaAdelante = new Pila<>();
        this.colaOperaciones = new Cola<>();
    }

    //Retorna la ruta completa del directorio actual.
    
    public String getRutaActual() {
        String ruta = directorioActual.getNombre();
        Carpeta temp = directorioActual.getPadre();
        while (temp != null) {
            ruta = temp.getNombre() + "/" + ruta;
            temp = temp.getPadre();
        }
        return "/" + ruta;
    }
    
    //Cambia el directorio actual a una subcarpeta por nombre (cd [nombre]).
    //Guarda el directorio actual en la pila "atras" y limpia la pila "adelante".
    
    public String cambiarDirectorio(String nombre) {
        Carpeta destino = directorioActual.buscarCarpeta(nombre);
        if (destino == null) {
            return "Error: no existe la carpeta '" + nombre + "' en el directorio actual.";
        }
        pilaAtras.push(directorioActual);
        pilaAdelante.limpiar();
        directorioActual = destino;
        return "Directorio actual: " + getRutaActual();
    }


    // Sube al directorio padre (cd ..).
    //Guarda el directorio actual en la pila "atras".
   
    public String subirDirectorio() {
        if (directorioActual.getPadre() == null) {
            return "Ya estas en la raiz. No puedes subir mas.";
        }
        pilaAtras.push(directorioActual);
        pilaAdelante.limpiar();
        directorioActual = directorioActual.getPadre();
        return "Directorio actual: " + getRutaActual();
    }

    /*
     * Regresa a la carpeta anterior (back).
     * Saca de la pila "atras" y empuja el actual en la pila "adelante".
     */
    public String back() {
        if (pilaAtras.estaVacia()) {
            return "No hay historial para retroceder.";
        }
        pilaAdelante.push(directorioActual);
        directorioActual = pilaAtras.pop();
        return "Volviste a: " + getRutaActual();
    }

    /*
     * Avanza en el historial (forward).
     * Saca de la pila "adelante" y empuja el actual en la pila "atras".
     */
    public String forward() {
        if (pilaAdelante.estaVacia()) {
            return "No hay historial para avanzar.";
        }
        pilaAtras.push(directorioActual);
        directorioActual = pilaAdelante.pop();
        return "Avanzaste a: " + getRutaActual();
    }

   
    //Crea una subcarpeta en el directorio actual (mkdir).
    public String mkdir(String nombre) {
        if (directorioActual.buscarCarpeta(nombre) != null) {
            return "Error: ya existe una carpeta llamada '" + nombre + "'.";
        }
        directorioActual.agregarCarpeta(new Carpeta(nombre));
        return "Carpeta '" + nombre + "' creada en " + getRutaActual();
    }

  
    //Elimina una subcarpeta vacia del directorio actual (rmdir).
    
    public String rmdir(String nombre) {
        Carpeta objetivo = directorioActual.buscarCarpeta(nombre);
        if (objetivo == null) {
            return "Error: no existe la carpeta '" + nombre + "'.";
        }
        if (!objetivo.estaVacia()) {
            return "Error: la carpeta '" + nombre + "' no esta vacia. Usa 'rm -r' para eliminarla con contenido.";
        }
        directorioActual.eliminarHijo(objetivo);
        return "Carpeta '" + nombre + "' eliminada.";
    }

    //Elimina un archivo del directorio actual (rm).
    
    public String rm(String nombreCompleto) {
        Archivo archivo = directorioActual.buscarArchivo(nombreCompleto);
        if (archivo == null) {
            return "Error: no existe el archivo '" + nombreCompleto + "'.";
        }
        directorioActual.eliminarHijo(archivo);
        return "Archivo '" + nombreCompleto + "' eliminado.";
    }

   
    //Elimina una subcarpeta y todo su contenido de forma recursiva (rm -r).
    
    public String rmRecursivo(String nombre) {
        Carpeta objetivo = directorioActual.buscarCarpeta(nombre);
        if (objetivo == null) {
            return "Error: no existe la carpeta '" + nombre + "'.";
        }
        eliminarRecursivo(objetivo);
        directorioActual.eliminarHijo(objetivo);
        return "Carpeta '" + nombre + "' y todo su contenido fueron eliminados.";
    }

    //Metodo privado, elimina recursivamente el contenido de una carpeta.
     
    private void eliminarRecursivo(Carpeta carpeta) {
        while (!carpeta.estaVacia()) {
            Object hijo = carpeta.getHijos().obtener(0);
            if (hijo instanceof Carpeta) {
                eliminarRecursivo((Carpeta) hijo);
            }
            carpeta.eliminarHijo(hijo);
        }
    }

   
    //Crea un archivo en el directorio actual (touch).
    
    public String touch(String nombre, String extension, double tamanioKB) {
        String nombreCompleto = nombre + "." + extension;
        if (directorioActual.buscarArchivo(nombreCompleto) != null) {
            return "Error: ya existe un archivo llamado '" + nombreCompleto + "'.";
        }
        Archivo nuevo = new Archivo(nombre, extension, tamanioKB,
                "[contenido simulado de " + nombreCompleto + "]");
        directorioActual.agregarArchivo(nuevo);
        return "Archivo '" + nombreCompleto + "' (" + tamanioKB + " KB) creado.";
    }

    /*
     * Lista el contenido del directorio actual (ls).
     * Muestra primero las carpetas y luego los archivos.
     */
    public String ls() {
        StringBuilder sb = new StringBuilder();
        sb.append("Contenido de ").append(getRutaActual()).append(":\n");

        boolean hayContenido = false;

        // Primero recorre la lista mostrando solo carpetas
        for (int i = 0; i < directorioActual.getHijos().getTamanio(); i++) {
            Object hijo = directorioActual.getHijos().obtener(i);
            if (hijo instanceof Carpeta) {
                sb.append("  ").append(hijo).append("\n");
                hayContenido = true;
            }
        }

        // Luego recorre la lista mostrando solo archivos
        for (int i = 0; i < directorioActual.getHijos().getTamanio(); i++) {
            Object hijo = directorioActual.getHijos().obtener(i);
            if (hijo instanceof Archivo) {
                sb.append("  ").append(hijo).append("\n");
                hayContenido = true;
            }
        }

        if (!hayContenido) {
            sb.append("  (directorio vacio)\n");
        }

        return sb.toString().trim();
    }

    /*
     * Busca un archivo en todo el arbol desde la raiz usando DFS iterativo.
     * Utiliza una Pila propia para simular la recursividad sin recursion.
     * Imprime cuantos nodos visito antes de encontrar el archivo.
     * Complejidad: O(n) donde n es el total de nodos del arbol.
     */
    public String searchDFS(String nombre) {
        // La pila almacena los nodos pendientes de visitar
        Pila<Object> pila = new Pila<>();
        int nodosVisitados = 0;

        // Se inicia el recorrido desde la raiz
        pila.push(raiz);

        while (!pila.estaVacia()) {
            Object actual = pila.pop();
            nodosVisitados++;

            if (actual instanceof Archivo) {
                Archivo arch = (Archivo) actual;
                // Se compara el nombre completo del archivo con el buscado
                if (arch.getNombreCompleto().equalsIgnoreCase(nombre)) {
                    return "DFS - Archivo encontrado: '" + nombre + "'\n"
                         + "  Nodos visitados: " + nodosVisitados;
                }

            } else if (actual instanceof Carpeta) {
                Carpeta carpeta = (Carpeta) actual;
                ListaEnlazada<Object> hijos = carpeta.getHijos();

                // Se apilan los hijos en orden inverso para mantener
                // el orden natural de izquierda a derecha al desapilar
                for (int i = hijos.getTamanio() - 1; i >= 0; i--) {
                    pila.push(hijos.obtener(i));
                }
            }
        }

        return "DFS - Archivo '" + nombre + "' no encontrado.\n"
             + "  Nodos visitados: " + nodosVisitados;
    }

    /*
     * Busca un archivo en todo el arbol desde la raiz usando BFS.
     * Utiliza una Cola propia para recorrer nivel por nivel.
     * Imprime cuantos nodos visito antes de encontrar el archivo.
     */
    public String searchBFS(String nombre) {
        // La cola mantiene los nodos en orden de nivel (FIFO)
        Cola<Object> cola = new Cola<>();
        int nodosVisitados = 0;

        // Se inicia el recorrido desde la raiz
        cola.enqueue(raiz);

        while (!cola.estaVacia()) {
            Object actual = cola.dequeue();
            nodosVisitados++;

            if (actual instanceof Archivo) {
                Archivo arch = (Archivo) actual;
                // Se compara el nombre completo del archivo con el buscado
                if (arch.getNombreCompleto().equalsIgnoreCase(nombre)) {
                    return "BFS - Archivo encontrado: '" + nombre + "'\n"
                         + "  Nodos visitados: " + nodosVisitados;
                }

            } else if (actual instanceof Carpeta) {
                Carpeta carpeta = (Carpeta) actual;
                ListaEnlazada<Object> hijos = carpeta.getHijos();

                // Se encolan los hijos en orden natural para procesar nivel por nivel
                for (int i = 0; i < hijos.getTamanio(); i++) {
                    cola.enqueue(hijos.obtener(i));
                }
            }
        }

        return "BFS - Archivo '" + nombre + "' no encontrado.\n"
             + "  Nodos visitados: " + nodosVisitados;
    }

    /*
     * Ordena los hijos del directorio actual por nombre o por tamanio (ls -sort).
     * Si hay mas de 5 elementos usa MergeSort; si hay 5 o menos usa QuickSort.
     */
    public String lsSort(String criterio) {
        ListaEnlazada<Object> hijos = directorioActual.getHijos();
        int total = hijos.getTamanio();

        if (total == 0) {
            return "El directorio esta vacio, nada que ordenar.";
        }

        if (!criterio.equalsIgnoreCase("nombre") && !criterio.equalsIgnoreCase("tamanio")) {
            return "Error: criterio invalido. Usa 'nombre' o 'tamanio'.";
        }

        if (total > 5) {
            // MergeSort para listas grandes
            Nodo<Object> cabezaOrdenada = mergeSort(hijos.getCabeza(), criterio);
            reconstruirLista(hijos, cabezaOrdenada);
        } else {
            // QuickSort para listas pequenias (5 o menos elementos)
            Nodo<Object> cabezaOrdenada = quickSort(hijos.getCabeza(), null, criterio);
            reconstruirLista(hijos, cabezaOrdenada);
        }

        return "Contenido de " + getRutaActual() + " (ordenado por " + criterio + "):\n"
             + listarHijos();
    }

    /*
     * Reconstruye la ListaEnlazada a partir de una cadena de nodos ya ordenada.
     * Actualiza el puntero cabeza y el tamanio de la lista.
     */
    private void reconstruirLista(ListaEnlazada<Object> lista, Nodo<Object> nuevaCabeza) {
        lista.limpiar();
        Nodo<Object> actual = nuevaCabeza;
        while (actual != null) {
            lista.agregar(actual.dato);
            actual = actual.siguiente;
        }
    }

    /*
     * Retorna el nombre o valor numerico usado para comparar dos nodos al ordenar.
     * Las carpetas se identifican por nombre; los archivos por nombre o tamanio.
     */
    private String claveOrden(Object objeto, String criterio) {
        if (objeto instanceof Carpeta) {
            // Las carpetas siempre se ordenan por nombre independientemente del criterio
            return ((Carpeta) objeto).getNombre().toLowerCase();
        }
        Archivo arch = (Archivo) objeto;
        if (criterio.equalsIgnoreCase("tamanio")) {
            // Se formatea con ceros a la izquierda para comparacion lexicografica correcta
            return String.format("%015.3f", arch.getTamanioKB());
        }
        return arch.getNombreCompleto().toLowerCase();
    }

    /*
     * Implementacion de MergeSort para ListaEnlazada propia.
     * Divide la lista en dos mitades, ordena cada mitad recursivamente
     * y las mezcla en orden.
     */
    private Nodo<Object> mergeSort(Nodo<Object> cabeza, String criterio) {
        // Caso base: lista vacia o de un solo elemento
        if (cabeza == null || cabeza.siguiente == null) {
            return cabeza;
        }

        // Encontrar el punto medio con punteros rapido y lento
        Nodo<Object> lento  = cabeza;
        Nodo<Object> rapido = cabeza.siguiente;

        while (rapido != null && rapido.siguiente != null) {
            lento  = lento.siguiente;
            rapido = rapido.siguiente.siguiente;
        }

        // Dividir la lista en dos mitades
        Nodo<Object> mitadDerecha = lento.siguiente;
        lento.siguiente = null;

        // Ordenar recursivamente cada mitad
        Nodo<Object> izquierda = mergeSort(cabeza, criterio);
        Nodo<Object> derecha   = mergeSort(mitadDerecha, criterio);

        // Mezclar las dos mitades ordenadas
        return mezclar(izquierda, derecha, criterio);
    }


    //Mezcla dos listas enlazadas ordenadas en una sola lista ordenada.
   
    private Nodo<Object> mezclar(Nodo<Object> izq, Nodo<Object> der, String criterio) {
        // Nodo centinela para simplificar el encadenamiento
        Nodo<Object> centinela = new Nodo<>(null);
        Nodo<Object> actual    = centinela;

        while (izq != null && der != null) {
            // Se compara la clave de cada nodo segun el criterio
            if (claveOrden(izq.dato, criterio).compareTo(claveOrden(der.dato, criterio)) <= 0) {
                actual.siguiente = izq;
                izq = izq.siguiente;
            } else {
                actual.siguiente = der;
                der = der.siguiente;
            }
            actual = actual.siguiente;
        }

        // Encadenar el resto de la lista que no se agoto
        if (izq != null) actual.siguiente = izq;
        if (der != null) actual.siguiente = der;

        return centinela.siguiente;
    }


    /*
     * Implementacion de QuickSort para ListaEnlazada propia.
     * Selecciona el ultimo nodo como pivote y particiona la lista.
     */
    private Nodo<Object> quickSort(Nodo<Object> cabeza, Nodo<Object> finIgnorado, String criterio) {
        // Caso base: lista vacia o de un solo elemento
        if (cabeza == null || cabeza.siguiente == null) {
            return cabeza;
        }

        // Usar el primer nodo como pivote
        Nodo<Object> pivote = cabeza;
        String clavePivote = claveOrden(pivote.dato, criterio);

        // Cabezas y colas de las dos sub-listas
        Nodo<Object> cabezaMenor = null;
        Nodo<Object> colaMenor  = null;
        Nodo<Object> cabezaMayor = null;
        Nodo<Object> colaMayor  = null;

        // Clasificar cada nodo (desde el segundo) en menor/igual o mayor
        Nodo<Object> actual = cabeza.siguiente;
        while (actual != null) {
            Nodo<Object> siguiente = actual.siguiente;
            actual.siguiente = null;

            if (claveOrden(actual.dato, criterio).compareTo(clavePivote) <= 0) {
                if (cabezaMenor == null) {
                    cabezaMenor = actual;
                    colaMenor  = actual;
                } else {
                    colaMenor.siguiente = actual;
                    colaMenor = actual;
                }
            } else {
                if (cabezaMayor == null) {
                    cabezaMayor = actual;
                    colaMayor   = actual;
                } else {
                    colaMayor.siguiente = actual;
                    colaMayor = actual;
                }
            }
            actual = siguiente;
        }

        // Ordenar recursivamente cada sub-lista
        cabezaMenor = quickSort(cabezaMenor, null, criterio);
        cabezaMayor = quickSort(cabezaMayor, null, criterio);

        // Concatenar: menores + pivote + mayores
        pivote.siguiente = cabezaMayor;

        if (cabezaMenor == null) {
            return pivote;
        }

        // Unir la sub-lista de menores con el pivote
        Nodo<Object> finMenor = cabezaMenor;
        while (finMenor.siguiente != null) {
            finMenor = finMenor.siguiente;
        }
        finMenor.siguiente = pivote;

        return cabezaMenor;
    }

        private String listarHijos() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < directorioActual.getHijos().getTamanio(); i++) {
            Object hijo = directorioActual.getHijos().obtener(i);
            if (hijo instanceof Carpeta) {
                sb.append("  ").append(hijo).append("\n");
            }
        }
        for (int i = 0; i < directorioActual.getHijos().getTamanio(); i++) {
            Object hijo = directorioActual.getHijos().obtener(i);
            if (hijo instanceof Archivo) {
                sb.append("  ").append(hijo).append("\n");
            }
        }
        return sb.toString().trim();
    }

    /*
     * Agrega una operacion a la cola de tareas pendientes (queue -add).
     * La cola sigue la logica FIFO: la primera operacion encolada es la primera en ejecutarse.
     */
    public String queueAdd(String operacion) {
        colaOperaciones.enqueue(operacion);
        return "Operacion agregada a la cola: [" + operacion + "]\n"
             + "  Total en cola: " + colaOperaciones.getTamanio();
    }

    //Procesa todas las operaciones de la cola en orden FIFO (queue -run).
   
    public String queueRun() {
        if (colaOperaciones.estaVacia()) {
            return "La cola de operaciones esta vacia. Usa 'queue -add' para agregar tareas.";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Procesando cola de operaciones (FIFO)...\n");

        int contador = 1;
        while (!colaOperaciones.estaVacia()) {
            String operacion = colaOperaciones.dequeue();
            sb.append("  [").append(contador++).append("] Ejecutando: ")
              .append(operacion).append(" ... OK\n");
        }

        sb.append("Cola procesada. Total ejecutadas: ").append(contador - 1);
        return sb.toString();
    }

    public Carpeta getRaiz() {
        return raiz;
    }

    public Carpeta getDirectorioActual() {
        return directorioActual;
    }
}
