package com.mycompany.proyectofinal.principal;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import dominio.SistemaArchivos;

//author Angely Castro, Valeria Sanchéz y Amanda Bolaños 
public class TestNavegacion {

    public static void main(String[] args) {
       System.out.print("PRUEBAS AISLADAS DE NAVEGACIÓN Y GESTIÓN");

        probarMkdirYLs();
        probarTouch();
        probarCd();
        probarBackYForward();
        probarRmdir();
        probarRm();
        probarRmRecursivo();

    }
    
    static void probarMkdirYLs() {
       System.out.print("PRUEBA 1: mkdir + ls");
        SistemaArchivos s = new SistemaArchivos();

        // Caso normal: crear carpetas
        System.out.println(s.mkdir("Documentos"));   // OK
        System.out.println(s.mkdir("Imágenes"));     // OK
        System.out.println(s.mkdir("Música"));       // OK

        // Caso límite: nombre duplicado
        System.out.println(s.mkdir("Documentos"));   // Error esperado

        // Verificar con ls
        System.out.println("\n" + s.ls());
        System.out.println("mkdir + ls: OK");
    }

    static void probarTouch() {
        System.out.print("PRUEBA 2: touch");
        SistemaArchivos s = new SistemaArchivos();

        // Caso normal: crear archivos
        System.out.println(s.touch("notas",  "txt", 4.5));    // OK
        System.out.println(s.touch("tarea1", "pdf", 120.0));  // OK
        System.out.println(s.touch("foto",   "png", 2048.0)); // OK

        // Caso límite: archivo duplicado
        System.out.println(s.touch("notas", "txt", 1.0));     // Error esperado

        // ls muestra carpetas primero, luego archivos
        System.out.println("\n" + s.ls());
        System.out.println("touch: OK");
    }

    static void probarCd() {
        System.out.print("PRUEBA 3: cd [nombre] + cd ..");
        SistemaArchivos s = new SistemaArchivos();

        s.mkdir("Documentos");
        System.out.println(s.cambiarDirectorio("Documentos"));
        System.out.println("Ruta: " + s.getRutaActual());     // /raiz/Documentos

        s.mkdir("Java");
        System.out.println(s.cambiarDirectorio("Java"));
        System.out.println("Ruta: " + s.getRutaActual());     // /raiz/Documentos/Java

        System.out.println(s.subirDirectorio());
        System.out.println("Ruta: " + s.getRutaActual());     // /raiz/Documentos

        System.out.println(s.subirDirectorio());
        System.out.println("Ruta: " + s.getRutaActual());     // /raiz

        // Caso límite: cd .. desde la raíz
        System.out.println(s.subirDirectorio());               // Error esperado

        // Caso límite: cd a carpeta inexistente
        System.out.println(s.cambiarDirectorio("NoExiste"));   // Error esperado

        System.out.println("cd: OK");
    }

    static void probarBackYForward() {
        System.out.print("PRUEBA 4: back + forward");
        SistemaArchivos s = new SistemaArchivos();

        s.mkdir("A");
        s.mkdir("B");
        s.mkdir("C");

        // Navegar A → B → C
        s.cambiarDirectorio("A");
        System.out.println("Entré a A. Ruta: " + s.getRutaActual());
        s.subirDirectorio();
        s.cambiarDirectorio("B");
        System.out.println("Entré a B. Ruta: " + s.getRutaActual());
        s.subirDirectorio();
        s.cambiarDirectorio("C");
        System.out.println("Entré a C. Ruta: " + s.getRutaActual());

        // back
        System.out.println("\n-- back --");
        System.out.println(s.back());
        System.out.println("-- back --");
        System.out.println(s.back());
        System.out.println("-- back --");
        System.out.println(s.back());

        // Caso límite: back sin historial
        System.out.println("-- back en límite --");
        System.out.println(s.back());                          // Error esperado

        // forward
        System.out.println("\n-- forward --");
        System.out.println(s.forward());
        System.out.println("-- forward --");
        System.out.println(s.forward());

        // Caso límite: forward sin historial
        System.out.println("-- forward en límite --");
        System.out.println(s.forward());                       // Error esperado

        System.out.println(" back + forward: OK");
    }

    
    static void probarRmdir() {
        System.out.print("PRUEBA 5: rmdir");
        SistemaArchivos s = new SistemaArchivos();

        s.mkdir("Vacía");
        s.mkdir("ConArchivos");
        s.cambiarDirectorio("ConArchivos");
        s.touch("archivo", "txt", 1.0);
        s.subirDirectorio();

        // Caso normal: eliminar carpeta vacía
        System.out.println(s.rmdir("Vacía"));                  // OK

        // Caso límite: carpeta con contenido
        System.out.println(s.rmdir("ConArchivos"));            // Error esperado

        // Caso límite: carpeta inexistente
        System.out.println(s.rmdir("NoExiste"));               // Error esperado

        System.out.println("\n" + s.ls());
        System.out.println("rmdir: OK");
    }

    
    static void probarRm() {
        System.out.print("PRUEBA 6: rm");
        SistemaArchivos s = new SistemaArchivos();

        s.touch("notas", "txt",  5.0);
        s.touch("foto",  "png", 200.0);

        System.out.println("Antes:\n" + s.ls());

        // Caso normal: eliminar archivo existente
        System.out.println(s.rm("notas.txt"));                 // OK

        // Caso límite: archivo inexistente
        System.out.println(s.rm("noExiste.pdf"));              // Error esperado

        System.out.println("\nDespués:\n" + s.ls());
        System.out.println("rm: OK");
    }

    static void probarRmRecursivo() {
        System.out.print("PRUEBA 7: rm -r");
        SistemaArchivos s = new SistemaArchivos();

        // Construir árbol anidado
        s.mkdir("Proyectos");
        s.cambiarDirectorio("Proyectos");
            s.mkdir("Java");
            s.cambiarDirectorio("Java");
                s.touch("Main", "java", 8.0);
                s.touch("Nodo", "java", 3.0);
            s.subirDirectorio();
            s.mkdir("Python");
            s.touch("readme", "txt", 1.0);
        s.subirDirectorio();

        System.out.println("Antes:\n" + s.ls());

        // Caso normal: eliminar carpeta con contenido anidado
        System.out.println(s.rmRecursivo("Proyectos"));        // OK

        // Caso límite: carpeta inexistente
        System.out.println(s.rmRecursivo("NoExiste"));         // Error esperado

        System.out.println("\nDespués:\n" + s.ls());
        System.out.println(" rm -r: OK");
    }
}

