/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package productos;

/**
 *
 * @author temporal
 */
public class Productos {

       private final int idProducto;
       private String nombre;
       private double precio;
       private static int contadorProducto;

    public Productos(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
        this.idProducto=++Productos.contadorProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public static int getContadorProducto() {
        return contadorProducto;
    }

    public static void setContadorProducto(int contadorProducto) {
        Productos.contadorProducto = contadorProducto;
    }

    public int getIdProducto() {
        return idProducto;
    }
    

    @Override
    public String toString() {
        return "Productos{" + "idProducto=" + idProducto + ", nombre=" + nombre + ", precio=" + precio + '}';
    }  
        
}
