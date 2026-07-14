/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package estructuras;


/*
 * Lista Enlazada Simple generica implementada desde cero.
 * No utiliza ninguna clase de java.util.
 * Es la estructura base que usan los nodos "Carpeta" para almacenar sus hijos.
 
 * @author Angely Castro, Amanda Bolaños, Valeria Sanchez
 */
public class ListaEnlazada<T> {
    private Nodo<T> cabeza;
    private int tamanio;
    
    public ListaEnlazada() {
        this.cabeza  = null;
        this.tamanio = 0;
    }
   
     //Agrega un elemento al final de la lista.
    public void agregar(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo<T> actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }
        tamanio++;
    }

   
    //Elimina la primera ocurrencia del dato indicado.
    public boolean eliminar(T dato) {
        if (cabeza == null) return false;

        // Caso especial: el elemento esta en la cabeza
        if (cabeza.dato.equals(dato)) {
            cabeza = cabeza.siguiente;
            tamanio--;
            return true;
        }

        // Buscar el elemento en el resto de la lista
        Nodo<T> actual = cabeza;
        while (actual.siguiente != null) {
            if (actual.siguiente.dato.equals(dato)) {
                actual.siguiente = actual.siguiente.siguiente;
                tamanio--;
                return true;
            }
            actual = actual.siguiente;
        }
        return false;
    }

    //Obtiene el elemento en la posicion indicada (base 0).
    public T obtener(int indice) {
        if (indice < 0 || indice >= tamanio) {
            throw new IndexOutOfBoundsException("Indice fuera de rango: " + indice);
        }
        Nodo<T> actual = cabeza;
        for (int i = 0; i < indice; i++) {
            actual = actual.siguiente;
        }
        return actual.dato;
    }

   
    //Verifica si la lista contiene el dato indicado.
    public boolean contiene(T dato) {
        Nodo<T> actual = cabeza;
        while (actual != null) {
            if (actual.dato.equals(dato)) return true;
            actual = actual.siguiente;
        }
        return false;
    }


    //Reemplaza el elemento en la posicion indicada
    public void establecer(int indice, T dato) {
        if (indice < 0 || indice >= tamanio) {
            throw new IndexOutOfBoundsException("Indice fuera de rango: " + indice);
        }
        Nodo<T> actual = cabeza;
        for (int i = 0; i < indice; i++) {
            actual = actual.siguiente;
        }
        actual.dato = dato;
    }

    
    //Devuelve el nodo cabeza para recorridos externos (ej. DFS, BFS, MergeSort).
    public Nodo<T> getCabeza() {
        return cabeza;
    }

    
    //Retorna la cantidad de elementos en la lista.
    public int getTamanio() {
        return tamanio;
    }

    public boolean estaVacia() {
        return tamanio == 0;
    }

    public void limpiar() {
        cabeza = null;
        tamanio = 0;
    }
}
