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
import java.util.Scanner;

public class U1A2UsoArreglos {

    // Se declara un arreglo estático de 10 posiciones para los objetos Producto.
    private static Producto[] productos = new Producto[10]; 
    private static int contador = 0; // Lleva la cuenta de los productos ingresados.
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;

        do {
            mostrarMenu();
            opcion = scanner.nextInt();
            scanner.nextLine(); // Consumir el salto de línea

            switch (opcion) {
                case 1:
                    cargarDatos();
                    break;
                case 2:
                    imprimirEnOrdenNormal();
                    break;
                case 3:
                    imprimirEnOrdenInverso();
                    break;
                case 4:
                    System.out.println("¡Saliendo del programa! ");
                    break;
                default:
                    System.out.println("Opción no válida. Por favor, selecciona un número del 1 al 4.");
                    break;
            }
        } while (opcion != 4);

        scanner.close();
    }

    // Muestra las opciones del menú.
    private static void mostrarMenu() {
        System.out.println("\n--- Menú de Productos ---");
        System.out.println("1) Cargar 10 productos");
        System.out.println("2) Imprimir en orden normal");
        System.out.println("3) Imprimir en orden inverso");
        System.out.println("4) Salir");
        System.out.print("Selecciona una opción: ");
    }

    // Implementación de la Opción 1: Cargar datos
    private static void cargarDatos() {
        if (contador < 10) {
            System.out.println("\n--- Carga de Productos ---");
            for (int i = 0; i < 10; i++) {
                if (contador < 10) {
                    System.out.print("Ingresa el nombre del producto #" + (i + 1) + ": ");
                    String nombre = scanner.nextLine();
                    System.out.print("Ingresa el precio de " + nombre + ": ");
                    double precio = scanner.nextDouble();
                    scanner.nextLine();
                    productos[contador] = new Producto(nombre, precio);
                    contador++;
                }
            }
            System.out.println("¡Carga de productos completada! ");
        } else {
            System.out.println("¡Los 10 productos ya han sido cargados! No se pueden agregar más.");
        }
    }

    // Implementación de la Opción 2: Imprimir en orden normal
    private static void imprimirEnOrdenNormal() {
        if (contador == 0) {
            System.out.println("No hay productos cargados para mostrar.");
            return;
        }

        System.out.println("\n--- Productos en Orden Normal ---");
        for (int i = 0; i < contador; i++) {
            System.out.println((i + 1) + ". " + productos[i]);
        }
    }

    // Implementación de la Opción 3: Imprimir en orden inverso
    private static void imprimirEnOrdenInverso() {
        if (contador == 0) {
            System.out.println("No hay productos cargados para mostrar.");
            return;
        }

        System.out.println("\n--- Productos en Orden Inverso ---");
        // Se recorre el arreglo desde la última posición válida hasta la primera.
        for (int i = contador - 1; i >= 0; i--) {
            System.out.println((contador - i) + ". " + productos[i]);
        }
    }
}