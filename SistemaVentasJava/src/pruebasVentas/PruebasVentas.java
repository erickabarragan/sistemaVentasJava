/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pruebasVentas;

import java.util.Scanner;
import orden.Orden;
import productos.Productos;

/**
 *
 * @author temporal
 */
public class PruebasVentas {
    
        public static void main(String[] args) {
            
            Orden orden1 = new Orden();
        
            Scanner sc= new Scanner(System.in);
            System.out.println("Ingrese el nombre de un producto : ");
            String nombre=sc.next();
            System.out.println("Ingrese el precio del producto : ");
            double precio=sc.nextDouble();
            Productos producto1 = new Productos(nombre, precio);
            
            System.out.println("Ingrese el nombre de un producto : ");
            nombre=sc.next();
            System.out.println("Ingrese el precio del producto : ");
            precio=sc.nextDouble();
            Productos producto2 = new Productos(nombre, precio);
            
            orden1.agregarProductos(producto1);
            orden1.agregarProductos(producto2);
            System.out.println(orden1);
    }
    
}
