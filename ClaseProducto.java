/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package claseproducto;

/**
 *
 * @author LENOVO 2026
 */
public class ClaseProducto {
    public static void main(String[] args) {
        Producto p1 = new Producto("P001", "Teclado", 15.50, 10);
        Producto p2 = new Producto("P002", "Mouse", 8.75, 25);

        p1.mostrarInformacion();
        p2.mostrarInformacion();

        // Intento de guardar un dato invalido
        try {
            p1.setPrecio(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("El precio de " + p1.getNombre() + " sigue siendo $" + p1.getPrecio());
    }
}