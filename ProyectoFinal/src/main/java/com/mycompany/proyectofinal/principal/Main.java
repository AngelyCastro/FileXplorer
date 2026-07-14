package com.mycompany.proyectofinal.principal;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import com.mycompany.proyectofinal.principal.Consola;
import com.mycompany.proyectofinal.principal.TestAlgoritmos;
import com.mycompany.proyectofinal.principal.TestEstructuras;
import com.mycompany.proyectofinal.principal.TestNavegacion;
import java.util.Scanner;

/*
 * Punto de entrada de FileXplorer Pro.
 * Permite elegir entre ejecutar las pruebas de algoritmos
 * o iniciar el CLI interactivo completo.
 *
 * @author Angely Castro, Valeria Sanchéz y Amanda Bolaños 
 */
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("  1. Iniciar CLI interactivo");
        System.out.println("  2. Ejecutar pruebas de Avance 1 (estructuras)");
        System.out.println("  3. Ejecutar pruebas de Avance 2 (navegacion)");
        System.out.println("  4. Ejecutar pruebas de Entrega Final (algoritmos)");
        System.out.print("\nSelecciona una opcion [1-4]: ");

        String opcion = sc.nextLine().trim();
        System.out.println();

        switch (opcion) {
            case "1":
                // Lanzar el CLI interactivo completo
                Consola consola = new Consola();
                consola.iniciar();
                break;
            case "2":
                // Pruebas aisladas del Avance 1
                TestEstructuras.main(args);
                break;
            case "3":
                // Pruebas aisladas del Avance 2
                TestNavegacion.main(args);
                        
                break;
            case "4":
                // Pruebas de algoritmos de la Entrega Final
                TestAlgoritmos.main(args);
                break;
            default:
                System.out.println("Opcion no valida. Iniciando CLI...");
                Consola consolaDefault = new Consola();
                consolaDefault.iniciar();
                break;
        }

        sc.close();
    }
}

