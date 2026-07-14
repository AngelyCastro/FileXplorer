/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dominio;

/*
 * Representa un nodo "Archivo" en el arbol de directorios.
 * Los archivos son hojas del arbol: no pueden tener hijos.
 * Contienen metadatos: nombre, extension, tamanio en KB y contenido simulado.
 *
 * @author Angely Castro Urena, Valeria Sanchez Roldan, Amanda Bolanos Alfaro
 */
public class Archivo {

    // Nombre del archivo sin extension. 
    private String nombre;

    //Extension del archivo (ej: "txt", "pdf", "java"). 
    private String extension;

    //Tamanio del archivo en kilobytes. */
    private double tamanioKB;

    // Contenido simulado del archivo. */
    private String contenido;

    public Archivo(String nombre, String extension, double tamanioKB, String contenido) {
        this.nombre  = nombre;
        this.extension = extension;
        this.tamanioKB  = tamanioKB;
        this.contenido  = contenido;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getExtension() {
        return extension;
    }

    public void setExtension(String extension) {
        this.extension = extension;
    }

    public double getTamanioKB() {
        return tamanioKB;
    }

    public void setTamanioKB(double tamanioKB) {
        this.tamanioKB = tamanioKB;
    }

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    //Retorna el nombre completo del archivo (nombre + "." + extension).
     
    public String getNombreCompleto() {
        return nombre + "." + extension;
    }

    //epresentacion en texto del archivo para mostrar en el sistema.
    
    @Override
    public String toString() {
        return "[ARCHIVO] " + getNombreCompleto() + " (" + tamanioKB + " KB)";
    }
}

