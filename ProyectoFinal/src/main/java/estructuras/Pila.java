/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package estructuras;

/*
 * Pila (Stack) genérica implementada desde cero con nodos enlazados.
 * Funciona bajo el principio LIFO 
 * Se usa para el historial de navegación: pila "atrás" y pila "adelante".
 *
 * @author Angely Castro, Amanada Bolaños, Valeria Sanchez
 */

public class Pila<T> {
    private Nodo<T> cima;
    private int tamanio;

    public Pila() {
        this.cima = null;
        this.tamanio = 0;
    }

    //Agrega (empuja) un elemento a la cima de la pila.
    public void push(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        nuevo.siguiente = cima;
        cima = nuevo;
        tamanio++;
    }

    
    //Extrae y retorna el elemento de la cima de la pila.
    public T pop() {
        if (estaVacia()) {
            throw new RuntimeException("La pila esta vacia. No se puede hacer pop.");
        }
        T dato = cima.dato;
        cima = cima.siguiente;
        tamanio--;
        return dato;
    }

    //Consulta el elemento en la cima sin extraerlo.
    public T peek() {
        if (estaVacia()) {
            throw new RuntimeException("La pila esta vacia. No se puede hacer peek.");
        }
        return cima.dato;
    }
    
    public boolean estaVacia() {
        return cima == null;
    }
    
    public int getTamanio() {
        return tamanio;
    }
    
    public void limpiar() {
        cima = null;
        tamanio = 0;
    }
}
