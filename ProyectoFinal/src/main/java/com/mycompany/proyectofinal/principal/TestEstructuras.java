package com.mycompany.proyectofinal.principal;


import estructuras.ListaEnlazada;
import estructuras.Pila;
import estructuras.Cola;
import dominio.Archivo;
import dominio.Carpeta;

/*
 * @author Angely Castro, Valeria Sanchéz y Amanda Bolaños 
 */
public class TestEstructuras {

    public static void main(String[] args) {
        System.out.println("PRUEBAS AISLADAS DE ESTRUCTURAS");

        probarListaEnlazada();
        probarPila();
        probarCola();
        probarArbolNario();

        
    }
     //Verifica: agregar, obtener, contiene, eliminar, tamaño, vacía.

    static void probarListaEnlazada() {
        System.out.println("PRUEBA 1: Lista Enlazada");

        ListaEnlazada<String> lista = new ListaEnlazada<>();

        // Prueba: lista vacía al inicio
        System.out.println("¿Lista vacía al inicio? " + lista.estaVacia());       // true
        System.out.println("Tamaño inicial: " + lista.getTamanio());      // 0

        // Prueba: agregar elementos
        lista.agregar("Documentos");
        lista.agregar("Imágenes");
        lista.agregar("Música");
        lista.agregar("Videos");
        System.out.println("\nSe agregaron 4 elementos.");
        System.out.println("Tamaño actual:  " + lista.getTamanio());      // 4
        System.out.println("¿Lista vacía ahora?  " + lista.estaVacia());      // false

        // Prueba: obtener por índice
        System.out.println("\nElemento en índice 0:  " + lista.obtener(0));      // Documentos
        System.out.println("Elemento en índice 2: " + lista.obtener(2));      // Música

        // Prueba: contiene
        System.out.println("\n¿Contiene 'Imágenes'?  " + lista.contiene("Imágenes"));  // true
        System.out.println("¿Contiene 'Descargas'?    " + lista.contiene("Descargas")); // false

        // Prueba: eliminar elemento existente
        boolean eliminado = lista.eliminar("Imágenes");
        System.out.println("\nSe eliminó 'Imágenes':  " + eliminado);            // true
        System.out.println("Tamaño tras eliminar:  " + lista.getTamanio());     // 3

        // Prueba: eliminar elemento inexistente
        boolean noExiste = lista.eliminar("Descargas");
        System.out.println("Eliminar 'Descargas' (no existe): " + noExiste);   // false

        // Prueba: recorrer la lista completa
        System.out.println("\nContenido final de la lista:");
        for (int i = 0; i < lista.getTamanio(); i++) {
            System.out.println("  [" + i + "] " + lista.obtener(i));
        }

        // Prueba: indice fuera de rango
        System.out.println("\nPrueba índice fuera de rango:");
        try {
            lista.obtener(99);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("  Excepción capturada correctamente: " + e.getMessage());
        }

        System.out.println("\n Lista Enlazada: OK");
    }

    /*
     * Prueba aislada de la Pila genérica.
     * Verifica: push, pop, peek, vacía, tamaño.
     * Simula el historial de navegación (back/forward).
     */
    static void probarPila() {
        System.out.println("PRUEBA 2: Pila (Stack) - Simulación de historial");

        Pila<String> pilaAtras    = new Pila<>();
        Pila<String> pilaAdelante = new Pila<>();

        // Prueba: pila vacía al inicio
        System.out.println("¿Pila vacía al inicio?  " + pilaAtras.estaVacia()); // true

        // Simulación de navegación: el usuario va a varias carpetas
        System.out.println("\nNavegando: raiz → Documentos → Java → Proyectos");
        pilaAtras.push("/raiz");
        pilaAtras.push("/raiz/Documentos");
        pilaAtras.push("/raiz/Documentos/Java");
        String actual = "/raiz/Documentos/Java/Proyectos";

        System.out.println("Directorio actual:  " + actual);
        System.out.println("Tamaño pila atrás:  " + pilaAtras.getTamanio()); // 3
        System.out.println("Cima (peek) pila atrás:  " + pilaAtras.peek());      // /raiz/Documentos/Java

        // Simulación: back (retroceder)
        System.out.println("\n-- Ejecutando: back --");
        pilaAdelante.push(actual);
        actual = pilaAtras.pop();
        System.out.println("Directorio actual:  " + actual);  // /raiz/Documentos/Java
        System.out.println("Tamaño pila atrás:  " + pilaAtras.getTamanio()); // 2
        System.out.println("Tamaño pila adelante:  " + pilaAdelante.getTamanio()); // 1

        // Simulación: back otra vez
        System.out.println("\n-- Ejecutando: back --");
        pilaAdelante.push(actual);
        actual = pilaAtras.pop();
        System.out.println("Directorio actual:" + actual);      // /raiz/Documentos

        // Simulación: forward (avanzar)
        System.out.println("\n-- Ejecutando: forward --");
        pilaAtras.push(actual);
        actual = pilaAdelante.pop();
        System.out.println("Directorio actual: " + actual);                 // /raiz/Documentos/Java

        // Prueba: pop en pila vacía
        System.out.println("\nPrueba pop en pila vacía:");
        Pila<String> pilaVacia = new Pila<>();
        try {
            pilaVacia.pop();
        } catch (RuntimeException e) {
            System.out.println("  Excepción capturada correctamente: " + e.getMessage());
        }

        System.out.println("\n Pila: OK");
    }


    /*
     * Prueba aislada de la Cola genérica.
     * Verifica: enqueue, dequeue, peek, vacía, tamaño, orden FIFO.
     * Simula el buffer de operaciones por lote.
     */
    static void probarCola() {
       System.out.println("PRUEBA 3: Cola (Queue) - Simulación de operaciones por lote");

        Cola<String> cola = new Cola<>();

        // Prueba: cola vacía al inicio
        System.out.println("¿Cola vacía al inicio?     " + cola.estaVacia()); // true

        // Agregar operaciones a la cola
        System.out.println("\nAgregando operaciones a la cola:");
        cola.enqueue("compress /raiz/Documentos/");
        System.out.println("  Encolada: compress /raiz/Documentos/");
        cola.enqueue("delete /raiz/Temporal/");
        System.out.println("  Encolada: delete /raiz/Temporal/");
        cola.enqueue("backup /raiz/Imágenes/");
        System.out.println("  Encolada: backup /raiz/Imágenes/");

        System.out.println("\nTamaño de la cola:  " + cola.getTamanio()); // 3
        System.out.println("Frente de la cola (peek):      " + cola.peek());       // compress...

        // Procesar la cola en orden FIFO
        System.out.println("\nProcesando cola (FIFO):");
        int orden = 1;
        while (!cola.estaVacia()) {
            String operacion = cola.dequeue();
            System.out.println("  [" + orden++ + "] Ejecutando: " + operacion + " ... OK");
        }
        System.out.println("Tamaño tras procesar:  " + cola.getTamanio()); // 0
        System.out.println("¿Cola vacía tras procesar?  " + cola.estaVacia()); // true

        // Prueba: dequeue en cola vacía
        System.out.println("\nPrueba dequeue en cola vacía:");
        try {
            cola.dequeue();
        } catch (RuntimeException e) {
            System.out.println("  Excepción capturada correctamente: " + e.getMessage());
        }

        System.out.println("\nCola: OK");
    }

    /*
     * Prueba aislada del Árbol N-ario.
     * Verifica: crear carpetas, agregar hijos, navegar con padre,
     * agregar archivos, buscar, eliminar.
     */
    static void probarArbolNario() {
        System.out.println("PRUEBA 4: Árbol N-ario (Carpeta + Archivo)");

        // Crear la raíz
        Carpeta raiz = new Carpeta("raiz");
        System.out.println("Raíz creada:    " + raiz);
        System.out.println("¿Padre de raíz es null?    " + (raiz.getPadre() == null)); // true

        // Agregar subcarpetas de primer nivel
        Carpeta documentos = new Carpeta("Documentos");
        Carpeta imagenes   = new Carpeta("Imágenes");
        Carpeta musica     = new Carpeta("Música");
        raiz.agregarCarpeta(documentos);
        raiz.agregarCarpeta(imagenes);
        raiz.agregarCarpeta(musica);

        System.out.println("\nSe agregaron 3 subcarpetas a raíz.");
        System.out.println("Hijos de raíz: " + raiz.getHijos().getTamanio()); // 3
        System.out.println("Padre de 'Documentos':  " + documentos.getPadre().getNombre()); // raiz

        // Agregar subcarpeta de segundo nivel
        Carpeta java = new Carpeta("Java");
        documentos.agregarCarpeta(java);
        System.out.println("\nSe agregó 'Java' dentro de 'Documentos'.");
        System.out.println("Padre de 'Java': " + java.getPadre().getNombre()); // Documentos

        // Agregar archivos
        Archivo tarea = new Archivo("tarea1", "pdf", 120.5, "Contenido de tarea 1");
        Archivo notas = new Archivo("notas", "txt", 4.2,   "Apuntes de clase");
        documentos.agregarArchivo(tarea);
        documentos.agregarArchivo(notas);

        System.out.println("\nSe agregaron 2 archivos a 'Documentos'.");
        System.out.println("Hijos de 'Documentos':    " + documentos.getHijos().getTamanio()); // 3 (1 carpeta + 2 archivos)

        // Mostrar contenido de Documentos
        System.out.println("\nContenido de /raiz/Documentos:");
        for (int i = 0; i < documentos.getHijos().getTamanio(); i++) {
            Object hijo = documentos.getHijos().obtener(i);
            System.out.println("  " + hijo);
        }

        // Buscar carpeta existente
        Carpeta encontrada = raiz.buscarCarpeta("Imágenes");
        System.out.println("\nBuscar 'Imágenes' en raíz:    " + (encontrada != null ? encontrada.getNombre() : "No encontrado")); // Imágenes

        // Buscar carpeta inexistente
        Carpeta noEncontrada = raiz.buscarCarpeta("Videos");
        System.out.println("Buscar 'Videos' en raíz:  " + (noEncontrada != null ? noEncontrada.getNombre() : "No encontrado")); // No encontrado

        // Buscar archivo
        Archivo archivoEncontrado = documentos.buscarArchivo("notas.txt");
        System.out.println("\nBuscar 'notas.txt':    " + (archivoEncontrado != null ? archivoEncontrado.toString() : "No encontrado"));

        // Eliminar archivo
        documentos.eliminarHijo(notas);
        System.out.println("\nSe eliminó 'notas.txt'.");
        System.out.println("Hijos de 'Documentos' tras eliminar: " + documentos.getHijos().getTamanio()); // 2

        // Verificar carpeta vacía
        System.out.println("\n¿'Música' está vacía?" + musica.estaVacia());    
        System.out.println("¿'Documentos' está vacía?" + documentos.estaVacia());   

        System.out.println("\n Árbol N-ario: OK");
    }
}

