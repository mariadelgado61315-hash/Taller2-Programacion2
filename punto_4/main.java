package punto_4;

import java.util.ArrayList;
import java.util.Scanner;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class main {
    public static void main(String[] args) {
        Scanner datosProducto = new Scanner(System.in);
        Scanner opcionIngresada = new Scanner(System.in);
        JFrame frame = new JFrame();
        frame.setLocationRelativeTo(null);
        ArrayList<punto_4.Producto> productos = new ArrayList<Producto>();
        boolean bandera = true;
        while (bandera == true) {
            System.out.println("Opciones:");
            System.out.println("  1. Ingresar producto.");
            System.out.println("  2. Listar productos.");
            System.out.println("  3. Buscar producto.");
            System.out.println("  4. Salir.");
            int opcion = opcionIngresada.nextInt();
            switch (opcion) {
                case 1:
                    System.out.println("Ingrese el nombre del producto:");
                    String nombre = datosProducto.next();
                    System.out.println("Ingrese la cantidad del producto:");
                    int cantidad = datosProducto.nextInt();
                    System.out.println("Ingrese el precio del producto:");
                    double precio = datosProducto.nextDouble();
                    punto_4.Producto producto = new Producto(nombre, cantidad, precio);
                    productos.add(producto);
                    
                    System.out.println("Producto agrego exitosamente");
                    break;
                case 2:
                    System.out.println("Lista de productos:");
                    for (Producto productoImprimir : productos) {
                        System.out.println(productoImprimir.nombre + " " + productoImprimir.cantidad + " " + productoImprimir.precio);                        
                    }
                    break;
                case 3:
                    System.out.println("Ingrese el nombre del producto a buscar:");
                    String nombreProductoABuscar = datosProducto.next();
                    for (Producto productoParaBuscar : productos) {
                        if (productoParaBuscar.nombre.equals(nombreProductoABuscar)) {
                            JOptionPane.showMessageDialog(frame, productoParaBuscar.nombre + "\n" + productoParaBuscar.cantidad + "\n" + productoParaBuscar.precio, "Producto encotrado", 1);
                        }
                    }
                    break;
                case 4:
                    bandera = false;
                    break;
            }
        }
        datosProducto.close();
        opcionIngresada.close();
        System.out.println("Programa finalizado");
    }
}