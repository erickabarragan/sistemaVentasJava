/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package orden;

import productos.Productos;

/**
 *
 * @author temporal
 */
public class Orden {
    
    private Productos []productos;
    private int Max_Productos;
    final int idOrden;
    private static int contadorOrden;
    private int contadorProductos;
    

    public Orden() {
        this.idOrden=++Orden.contadorOrden;
        this.Max_Productos=10;
        this.productos= new Productos[Max_Productos];
    }

    
    public void agregarProductos(Productos producto){
        if (contadorProductos<Max_Productos) {
            this.productos[this.contadorProductos++]=producto;
        }else{
            System.out.println("Ah alcanzado el limite de productos que es : "+Max_Productos);
        }
        
    }
    
    public double calcularTotal(){
        double total=0;
        for(int i=0; i <contadorProductos; i++){
            var product =this.productos[i];
            total+=product.getPrecio();
        }
        return total;
    }
    
//    public void mostrarOrden(){
//        System.out.println("*** Sistema de Ventas ***\n\tId de la Orden : "+this.idOrden+"\n\tTotal de la Orden : "+this.calcularTotal()+"\n\tProductos de la Orden : ");
//        for (int i=0; i <this.contadorProductos; i++) {
//            System.out.println("\t"+this.productos[i]);
//        }      
//    }
    
    
    public String toString(){
        var resultado="*** Sistema de Ventas ***\n\tId de la Orden : "+this.idOrden+"\n\tTotal de la Orden : "
                +this.calcularTotal()+"\n\tProductos de la Orden : ";
        for (int i=0; i <this.contadorProductos; i++) {
            resultado+="\n\t\t"+this.productos[i];
        }
        
        return resultado;
    }
    
    public int getIdOrden() {
        return idOrden;
    }
    
    public static int getContadorOrden() {
        return contadorOrden;
    }

    public static void setContadorOrden(int aContadorOrden) {
        contadorOrden = aContadorOrden;
    }
    
    
    public Productos[] getProductos() {
        return productos;
    }

    public void setProductos(Productos[] productos) {
        this.productos = productos;
    }

    public int getContadorProductos() {
        return contadorProductos;
    }

    public void setContadorProductos(int contadorProductos) {
        this.contadorProductos = contadorProductos;
    } 
    
}




