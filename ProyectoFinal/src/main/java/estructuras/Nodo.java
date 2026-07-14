/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package estructuras;

/**
 * Nodo genérico utilizado por la Lista, Pila y Cola.
 * Almacena un dato de tipo T y una referencia al siguiente nodo.
 *
 * @author Angely Castro, Amanda Bolaños, Valeria Sanchez
 */
public class Nodo<T> {

    public T dato;
    public Nodo<T> siguiente;

    public Nodo(T dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}

