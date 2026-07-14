package com.mycompany.proyectofinal.principal;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import dominio.SistemaArchivos;
import java.util.Scanner;

/*
 * Clase que gestiona la interfaz de linea de comandos (CLI) interactiva.
 * Recibe los comandos del usuario, los interpreta y los delega
 * al SistemaArchivos para su ejecucion.
 *
 * @author Angely Castro, Valeria Sanchéz y Amanda Bolaños 
 */
public class Consola {

    private SistemaArchivos sistema;

    private Scanner scanner;

  
    //Constructor: inicializa la consola con un sistema de archivos nuevo.
    public Consola() {
        this.sistema = new SistemaArchivos();
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        mostrarBienvenida();

        boolean ejecutando = true;

        while (ejecutando) {
            //ruta actual del directorio
            System.out.print(sistema.getRutaActual() + " > ");
            String entrada = scanner.nextLine().trim();

            if (entrada.isEmpty()) continue;

            // Verifica si el usuario quiere salir
            if (entrada.equalsIgnoreCase("exit") || entrada.equalsIgnoreCase("quit")) {
                ejecutando = false;
                System.out.println("Hasta luego!");
                continue;
            }

            // Procesa el comando y mostrar el resultado
            String resultado = procesarComando(entrada);
            System.out.println(resultado);
            System.out.println();
        }

        scanner.close();
    }

     //Interpreta la linea de entrada y delega al metodo correspondiente
     
    private String procesarComando(String entrada) {
        String[] partes  = entrada.split("\\s+");
        String   comando = partes[0].toLowerCase();

        switch (comando) {

            case "help":
                return mostrarAyuda();

            //Listar contenido
            case "ls":
                // ls -sort ordena el contenido del directorio actual
                if (partes.length >= 3 && partes[1].equals("-sort")) {
                    return sistema.lsSort(partes[2]);
                }
                return sistema.ls();

            //Cambiar directorio
            case "cd":
                if (partes.length < 2)
                    return "Uso: cd [nombre]  |  cd ..";
                if (partes[1].equals(".."))
                    return sistema.subirDirectorio();
                return sistema.cambiarDirectorio(partes[1]);

            //Crear carpeta
            case "mkdir":
                if (partes.length < 2)
                    return "Uso: mkdir [nombre]";
                return sistema.mkdir(partes[1]);

            //Eliminar carpeta vacia
            case "rmdir":
                if (partes.length < 2)
                    return "Uso: rmdir [nombre]";
                return sistema.rmdir(partes[1]);

            //Eliminar archivo o carpeta con contenido
            case "rm":
                if (partes.length < 2)
                    return "Uso: rm [archivo]  |  rm -r [carpeta]";
                if (partes[1].equals("-r")) {
                    if (partes.length < 3) return "Uso: rm -r [nombre]";
                    return sistema.rmRecursivo(partes[2]);
                }
                return sistema.rm(partes[1]);

            // Crear archivo
            case "touch":
               
                if (partes.length < 3)
                    return "Uso: touch [nombre.ext] [tamanioKB]";
                String[] nombreExt = partes[1].split("\\.");
                if (nombreExt.length < 2)
                    return "Error: el archivo debe tener extension. Ej: touch notas.txt 5";
                try {
                    double kb = Double.parseDouble(partes[2]);
                    return sistema.touch(nombreExt[0], nombreExt[1], kb);
                } catch (NumberFormatException e) {
                    return "Error: el tamanio debe ser un numero. Ej: touch notas.txt 5";
                }

            //  Historial: retroceder 
            case "back":
                return sistema.back();

            //  Historial: avanzar 
            case "forward":
                return sistema.forward();

            //  Busqueda DFS y BFS 
            case "search":
                if (partes.length < 3)
                    return "Uso: search -dfs [nombre.ext]  |  search -bfs [nombre.ext]";
                if (partes[1].equals("-dfs")) {
                    return sistema.searchDFS(partes[2]);
                }
                if (partes[1].equals("-bfs")) {
                    return sistema.searchBFS(partes[2]);
                }
                return "Uso: search -dfs [nombre.ext]  |  search -bfs [nombre.ext]";

            case "queue":
                if (partes.length < 2)
                    return "Uso: queue -add [operacion]  |  queue -run";
                if (partes[1].equals("-add")) {
                    if (partes.length < 3) return "Uso: queue -add [operacion]";
                    // Reconstruir la operacion completa si contiene espacios
                    StringBuilder op = new StringBuilder();
                    for (int i = 2; i < partes.length; i++) {
                        if (i > 2) op.append(" ");
                        op.append(partes[i]);
                    }
                    return sistema.queueAdd(op.toString());
                }
                if (partes[1].equals("-run")) {
                    return sistema.queueRun();
                }
                return "Uso: queue -add [operacion]  |  queue -run";

            default:
                return "Comando no reconocido: '" + comando + "'. Escribe 'help' para ver los disponibles.";
        }
    }

 
    private void mostrarBienvenida() {
        System.out.println("Escribe 'help' para ver los comandos disponibles.\n");
    }

    
    private String mostrarAyuda() {
        return 
             "     COMANDOS DISPONIBLES      \n"
           
             + " NAVEGACION:\n"
             + "   ls                Lista el contenido del directorio\n"
             + "   ls -sort nombre   Ordena por nombre\n"
             + "   ls -sort tamanio  Ordena por tamanio en KB\n"
             + "   cd [nombre]       Entra a una subcarpeta\n"
             + "   cd ..             Sube al directorio padre\n"
             + "\n"
             + " GESTION:\n"
             + "   mkdir [nombre]    Crea una carpeta\n"
             + "   rmdir [nombre]    Elimina una carpeta vacia\n"
             + "   rm [nombre.ext]   Elimina un archivo\n"
             + "   rm -r [nombre]    Elimina carpeta y su contenido\n"
             + "   touch [nombre.ext] [KB]  rea un archivo con tamanio en KB\n"
             + "\n"
             + " HISTORIAL:\n"
             + "   back   Regresa al directorio anterior\n"
             + "   forward    Avanza en el historial\n"
             + "\n"
             + " BUSQUEDA:\n"
             + "   search -dfs [nombre.ext]    Busqueda en profundidad (usa Pila)\n"
             + "   search -bfs [nombre.ext]    Busqueda en anchura (usa Cola)\n"
             + "\n"
             + " OPERACIONES POR LOTE:\n"
             + "   queue -add [operacion]      Agrega una tarea a la cola\n"
             + "   queue -run                  Ejecuta todas las tareas (FIFO)\n"
             + "\n"
             + " OTROS:\n"
             + "   help    Muestra esta ayuda\n"
             + "   exit     Sale del sistema\n"
             ;
    }
}
