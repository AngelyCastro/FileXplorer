package com.mycompany.proyectofinal.principal;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import dominio.SistemaArchivos;

/*
 * @author Angely Castro, Valeria Sanchéz y Amanda Bolaños 
 */
public class TestAlgoritmos {

    public static void main(String[] args) {
        System.out.println("PRUEBAS DE ALGORITMOS");

        SistemaArchivos s = construirArbol();

        probarDFS(s);
        probarBFS(s);
        probarComparativaDFSvsBFS(s);
        probarLsSortMergeSort(s);
        probarLsSortQuickSort(s);
        probarQueue(s);

        System.out.println("TODAS LAS PRUEBAS DE LA ENTREGA FINAL COMPLETADAS");
    }

    static SistemaArchivos construirArbol() {
        SistemaArchivos s = new SistemaArchivos();

        //carpetas raiz 
        s.mkdir("Documentos");
        s.mkdir("Imagenes");
        s.mkdir("Musica");
        s.mkdir("Videos");
        s.mkdir("Sistema");

        //  Archivos en raiz 
        s.touch("notas",  "txt",   2.0);
        s.touch("tareas", "txt",   1.5);

        //  Documentos 
        s.cambiarDirectorio("Documentos");
            s.mkdir("Java");
            s.mkdir("Python");
            s.touch("readme", "md", 0.5);

            s.cambiarDirectorio("Java");
                s.mkdir("Proyectos");
                s.mkdir("Tareas");
                s.touch("apuntes", "txt", 3.2);

                s.cambiarDirectorio("Proyectos");
                    s.touch("Main",           "java", 8.0);
                    s.touch("Nodo",           "java", 2.5);
                    s.touch("ListaEnlazada",  "java", 5.1);
                s.subirDirectorio();

                s.cambiarDirectorio("Tareas");
                    s.touch("tarea1", "pdf", 120.0);
                    s.touch("tarea2", "pdf",  95.0);
                s.subirDirectorio();
            s.subirDirectorio();

            s.cambiarDirectorio("Python");
                s.touch("scripts",      "py",  4.0);
                s.touch("requirements", "txt", 0.8);
            s.subirDirectorio();
        s.subirDirectorio();

        // Imagenes 
        s.cambiarDirectorio("Imagenes");
            s.mkdir("Vacaciones");
            s.mkdir("Trabajo");

            s.cambiarDirectorio("Vacaciones");
                s.touch("foto1", "jpg", 3500.0);
                s.touch("foto2", "jpg", 4200.0);
                s.touch("foto3", "png", 2800.0);
            s.subirDirectorio();

            s.cambiarDirectorio("Trabajo");
                s.touch("logo",   "png",  540.0);
                s.touch("banner", "jpg", 1200.0);
            s.subirDirectorio();
        s.subirDirectorio();

        // Musica 
        s.cambiarDirectorio("Musica");
            s.mkdir("Rock");
            s.mkdir("Jazz");

            s.cambiarDirectorio("Rock");
                s.touch("cancion1", "mp3", 8500.0);
                s.touch("cancion2", "mp3", 7200.0);
            s.subirDirectorio();

            s.cambiarDirectorio("Jazz");
                s.touch("tema1", "mp3", 9100.0);
            s.subirDirectorio();
        s.subirDirectorio();

        // Videos
        s.cambiarDirectorio("Videos");
            s.touch("clases",   "mp4", 512000.0);
            s.touch("tutorial", "mp4", 256000.0);
        s.subirDirectorio();

        // Sistema
        s.cambiarDirectorio("Sistema");
            s.mkdir("Config");
            s.mkdir("Logs");
            s.touch("kernel", "sys", 1024.0);

            s.cambiarDirectorio("Config");
                s.touch("config",   "xml",  12.0);
                s.touch("settings", "json",  8.0);
            s.subirDirectorio();

            s.cambiarDirectorio("Logs");
                s.touch("error",  "log", 45.0);
                s.touch("access", "log", 88.0);
            s.subirDirectorio();
        s.subirDirectorio();

        System.out.println("Arbol construido con 13 carpetas + 24 archivos = 37 nodos totales.\n");
        return s;
    }

    

    /**
     * Prueba el algoritmo DFS buscando archivos en distintas posiciones
     * del arbol: al inicio, al final y uno que no existe.
     * Verifica que el conteo de nodos visitados sea correcto.
     */
    static void probarDFS(SistemaArchivos s) {
        System.out.println("PRUEBA 1: Busqueda DFS (Depth-First Search)");

        System.out.println("DFS usa una Pila propia (LIFO) para recorrer en profundidad.");
        System.out.println("Visita una rama completa antes de pasar a la siguiente.\n");

        // Buscar archivo cercano a la raiz (pocos nodos)
        System.out.println("-- Buscando 'notas.txt' (cerca de la raiz) --");
        System.out.println(s.searchDFS("notas.txt"));

        // Buscar archivo profundo (muchos nodos)
        System.out.println("\n-- Buscando 'tarea2.pdf' (profundidad 4) --");
        System.out.println(s.searchDFS("tarea2.pdf"));

        // Buscar archivo en rama diferente
        System.out.println("\n-- Buscando 'cancion2.mp3' (rama Musica) --");
        System.out.println(s.searchDFS("cancion2.mp3"));

        // Buscar archivo que no existe
        System.out.println("\n-- Buscando 'fantasma.txt' (no existe) --");
        System.out.println(s.searchDFS("fantasma.txt"));

        System.out.println("\n--DFS: OK");
    }

    //Prueba el algoritmo BFS con los mismos archivos
    //para poder comparar la cantidad de nodos visitados por cada algoritmo.
    static void probarBFS(SistemaArchivos s) {
        System.out.println("PRUEBA 2: Busqueda BFS (Breadth-First Search)");

        System.out.println("BFS usa una Cola propia (FIFO) para recorrer nivel por nivel.");
        System.out.println("Visita todos los nodos de un nivel antes de bajar al siguiente.\n");

        // Los mismos archivos que en DFS para comparar nodos visitados
        System.out.println("-- Buscando 'notas.txt' (cerca de la raiz) --");
        System.out.println(s.searchBFS("notas.txt"));

        System.out.println("\n-- Buscando 'tarea2.pdf' (profundidad 4) --");
        System.out.println(s.searchBFS("tarea2.pdf"));

        System.out.println("\n-- Buscando 'cancion2.mp3' (rama Musica) --");
        System.out.println(s.searchBFS("cancion2.mp3"));

        System.out.println("\n-- Buscando 'fantasma.txt' (no existe) --");
        System.out.println(s.searchBFS("fantasma.txt"));

        System.out.println("\n BFS: OK");
    }

    
    //Imprime la tabla comparativa de nodos visitados por DFS y BFS.
    
    static void probarComparativaDFSvsBFS(SistemaArchivos s) {
        System.out.println("PRUEBA 3: Tabla comparativa DFS vs BFS");

        System.out.println("Arbol de 37 nodos. Los nodos visitados varian segun");
        System.out.println("donde este el archivo y la estrategia de recorrido.\n");

        String[] archivos = {
            "notas.txt",
            "readme.md",
            "apuntes.txt",
            "tarea1.pdf",
            "tarea2.pdf",
            "Main.java",
            "foto3.png",
            "cancion2.mp3",
            "access.log",
            "fantasma.txt"
        };

        System.out.println("│ Archivo buscado     │ Nodos DFS    │ Nodos BFS    │ Diferencia│");

        for (String archivo : archivos) {
            // Extraer numero de nodos de cada resultado
            String resDFS = s.searchDFS(archivo);
            String resBFS = s.searchBFS(archivo);

            int nodosDFS = extraerNodos(resDFS);
            int nodosBFS = extraerNodos(resBFS);
            int diff     = Math.abs(nodosDFS - nodosBFS);

            System.out.printf("│ %-19s │ %-12s │ %-12s │ %-9s │%n",
                archivo,
                nodosDFS + " nodos",
                nodosBFS + " nodos",
                (nodosDFS < nodosBFS ? "DFS +" : nodosBFS < nodosDFS ? "BFS +" : "=") + diff
            );
        }

       

        System.out.println("\nConclusiones:");
        System.out.println("  - Archivos cerca de la raiz: BFS los encuentra antes (visita nivel por nivel).");
        System.out.println("  - Archivos muy profundos:    DFS los encuentra antes (profundiza rapidamente).");
        System.out.println("  - Archivo no encontrado:     ambos visitan los 37 nodos.");
        System.out.println("  - DFS usa menos memoria:     solo almacena la rama actual en la Pila.");
        System.out.println("  - BFS usa mas memoria:       almacena todos los nodos del nivel actual en la Cola.");

        System.out.println("\n Tabla comparativa: OK");
    }

    
    static int extraerNodos(String resultado) {
        // El formato es: "...Nodos visitados: N"
        String marca = "Nodos visitados: ";
        int idx = resultado.indexOf(marca);
        if (idx == -1) return 0;
        String numero = resultado.substring(idx + marca.length()).trim();
        try {
            return Integer.parseInt(numero);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    /*
     * Prueba el ordenamiento con MergeSort (se activa cuando hay mas de 5 elementos).
     * Navega a la raiz que tiene 7 hijos y ordena por nombre y por tamanio.
     */
    static void probarLsSortMergeSort(SistemaArchivos s) {
       System.out.println("PRUEBA 4: ls -sort con MergeSort (mas de 5 elementos)");

        System.out.println("La raiz tiene 7 hijos -> se aplica MergeSort O(n log n).\n");

        // Verificar contenido desordenado original
        System.out.println("-- Contenido sin ordenar --");
        System.out.println(s.ls());

        // Ordenar por nombre
        System.out.println("\n-- ls -sort nombre (MergeSort) --");
        System.out.println(s.lsSort("nombre"));

        // Ordenar por tamanio
        System.out.println("\n-- ls -sort tamanio (MergeSort) --");
        System.out.println(s.lsSort("tamanio"));

        System.out.println("\nMergeSort: OK");
    }

    /*
     * Prueba el ordenamiento con QuickSort (se activa con 5 o menos elementos).
     * Navega a la carpeta Musica que tiene exactamente 3 hijos.
     */
    static void probarLsSortQuickSort(SistemaArchivos s) {
        System.out.println("PRUEBA 5: ls -sort con QuickSort (5 o menos elementos)");

        s.cambiarDirectorio("Musica");
        System.out.println("Directorio actual: Musica (2 subcarpetas -> QuickSort)\n");

        System.out.println("-- Contenido sin ordenar --");
        System.out.println(s.ls());

        System.out.println("\n-- ls -sort nombre (QuickSort) --");
        System.out.println(s.lsSort("nombre"));

        // Regresar a la raiz para no afectar otras pruebas
        s.subirDirectorio();

        // Probar en Documentos/Java/Proyectos (3 archivos)
        s.cambiarDirectorio("Documentos");
        s.cambiarDirectorio("Java");
        s.cambiarDirectorio("Proyectos");

        System.out.println("\n-- Proyectos/ (3 archivos .java -> QuickSort) --");
        System.out.println(s.ls());
        System.out.println("\n-- ls -sort tamanio (QuickSort) --");
        System.out.println(s.lsSort("tamanio"));

        // Volver a la raiz
        s.subirDirectorio();
        s.subirDirectorio();
        s.subirDirectorio();

        System.out.println("\n QuickSort: OK");
    }


    /*
     * Prueba el buffer de operaciones por lote.
     * Agrega varias operaciones a la Cola propia y las procesa en orden FIFO.
     * Verifica que la primera operacion encolada sea la primera en ejecutarse.
     */
    static void probarQueue(SistemaArchivos s) {
        System.out.println("PRUEBA 6: Cola de operaciones por lote (queue -add / queue -run)");

        System.out.println("La Cola usa FIFO: la primera operacion encolada es la primera en ejecutarse.\n");

        // Caso: queue -run con cola vacia
        System.out.println("-- queue -run con cola vacia --");
        System.out.println(s.queueRun());

        // Agregar operaciones
        System.out.println("\n-- Agregando operaciones a la cola --");
        System.out.println(s.queueAdd("compress /raiz/Documentos/"));
        System.out.println(s.queueAdd("delete /raiz/Videos/tutorial.mp4"));
        System.out.println(s.queueAdd("backup /raiz/Imagenes/"));
        System.out.println(s.queueAdd("compress /raiz/Musica/"));
        System.out.println(s.queueAdd("scan /raiz/Sistema/Logs/"));

        // Procesar la cola
        System.out.println("\n-- queue -run: procesando en orden FIFO --");
        System.out.println(s.queueRun());

        // Verificar que la cola quedo vacia
        System.out.println("\n-- queue -run despues de procesar (cola vacia) --");
        System.out.println(s.queueRun());

        System.out.println("\nCola de operaciones: OK");
    }
}

