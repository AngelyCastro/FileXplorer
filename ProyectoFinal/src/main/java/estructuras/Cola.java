/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package estructuras;

/*
 * Cola (Queue) generica implementada desde cero con nodos enlazados.
 * Funciona bajo el principio FIFO (First In, First Out).
 * Se usa como buffer de operaciones por lote (queue -add / queue -run)
 * y como estructura auxiliar en el algoritmo BFS.
 * No utiliza ninguna clase de java.util.
 *
 * @author Angely Castro Urena, Valeria Sanchez Roldan, Amanda Bolanos Alfaro
 */
public class Cola<T> {
    private Nodo<T> frente;
    private Nodo<T> ultimo;
    private int tamanio;

    public Cola() {
        this.frente  = null;
        this.ultimo  = null;
        this.tamanio = 0;
    }

    // Agrega un elemento al final de la cola.
   
    public void enqueue(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (estaVacia()) {
            frente = nuevo;
            ultimo = nuevo;
        } else {
            ultimo.siguiente = nuevo;
            ultimo = nuevo;
        }
        tamanio++;
    }

    //Extrae y retorna el elemento del frente de la cola
     
    public T dequeue() {
        if (estaVacia()) {
            throw new RuntimeException("La cola esta vacia. No se puede hacer dequeue.");
        }
        T dato = frente.dato;
        frente = frente.siguiente;
        if (frente == null) {
            ultimo = null;
        }
        tamanio--;
        return dato;
    }

    //Consulta el elemento al frente sin extraerlo.
     
    public T peek() {
        if (estaVacia()) {
            throw new RuntimeException("La cola esta vacia. No se puede hacer peek.");
        }
        return frente.dato;
    }
    
    public boolean estaVacia() {
        return frente == null;
    }
    
    public int getTamanio() {
        return tamanio;
    }

    public void limpiar() {
        frente = null;
        ultimo = null;
        tamanio = 0;
    }
}
