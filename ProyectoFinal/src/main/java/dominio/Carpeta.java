/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dominio;

import estructuras.ListaEnlazada;
import java.time.LocalDate;

/*
 * Representa un nodo "Carpeta" en el arbol N-ario de directorios.
 * Cada carpeta tiene nombre, fecha de creacion, referencia al padre
 * y una ListaEnlazada propia que almacena sus hijos.
 * Los hijos pueden ser instancias de Carpeta o de Archivo.
 *
 * @author Angely Castro Urena, Valeria Sanchez Roldan, Amanda Bolanos Alfaro
 */
public class Carpeta {

    //Nombre de la carpeta.
    private String nombre;

    //Fecha en que fue creada la carpeta.
    private LocalDate fechaCreacion;

    
    //Lista enlazada propia que almacena los hijos de esta carpeta.
    // Un hijo puede ser de tipo Carpeta o Archivo.
   
    private ListaEnlazada<Object> hijos;

    //Referencia a la carpeta padre. null si es la raiz.
    private Carpeta padre;

    
    //Constructor que inicializa la carpeta con un nombre.
    //La fecha de creacion se asigna automaticamente al dia actual.
    public Carpeta(String nombre) {
        this.nombre = nombre;
        this.fechaCreacion = LocalDate.now();
        this.hijos = new ListaEnlazada<>();
        this.padre = null;
    }


   
    // Agrega una subcarpeta como hija de esta carpeta.
    //Establece el padre de la subcarpeta automaticamente.
     
    public void agregarCarpeta(Carpeta carpeta) {
        carpeta.setPadre(this);
        hijos.agregar(carpeta);
    }

    //Agrega un archivo como hijo de esta carpeta.
    
    public void agregarArchivo(Archivo archivo) {
        hijos.agregar(archivo);
    }

    
    //Busca y retorna una subcarpeta por nombre.

    public Carpeta buscarCarpeta(String nombre) {
        for (int i = 0; i < hijos.getTamanio(); i++) {
            Object hijo = hijos.obtener(i);
            if (hijo instanceof Carpeta) {
                Carpeta c = (Carpeta) hijo;
                if (c.getNombre().equalsIgnoreCase(nombre)) {
                    return c;
                }
            }
        }
        return null;
    }

     //Busca y retorna un archivo por nombre completo (nombre.ext).
    
    public Archivo buscarArchivo(String nombreCompleto) {
        for (int i = 0; i < hijos.getTamanio(); i++) {
            Object hijo = hijos.obtener(i);
            if (hijo instanceof Archivo) {
                Archivo a = (Archivo) hijo;
                if (a.getNombreCompleto().equalsIgnoreCase(nombreCompleto)) {
                    return a;
                }
            }
        }
        return null;
    }

  
    //Elimina un hijo (carpeta o archivo) de la lista de hijos.
    
    public boolean eliminarHijo(Object hijo) {
        return hijos.eliminar(hijo);
    }

   
   //Indica si la carpeta no tiene hijos (esta vacia).
    
    public boolean estaVacia() {
        return hijos.estaVacia();
    }


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public LocalDate getFechaCreacion() {
        return fechaCreacion;
    }

    public ListaEnlazada<Object> getHijos() {
        return hijos;
    }

    public Carpeta getPadre() {
        return padre;
    }

    public void setPadre(Carpeta padre) {
        this.padre = padre;
    }

    //Representacion en texto de la carpeta para mostrar en el sistema.
    @Override
    public String toString() {
        return "[CARPETA] " + nombre + "/ (creada: " + fechaCreacion + ")";
    }
}
