    /*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package u1a2usoarreglos;

/**
 *
 * @author Manuel Soto (Stll)
 */
// Archivo: Producto.java
public class Producto {
    // Atributos de la clase
    private String nombre;
    private double precio;

    // Constructor para inicializar los objetos
    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    // Métodos para obtener los valores (getters)
    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    // Método toString para representar el objeto como una cadena de texto
    @Override
    public String toString() {
        return "Nombre: " + nombre + ", Precio: $" + precio;
    }
}
