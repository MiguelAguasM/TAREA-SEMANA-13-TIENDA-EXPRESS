/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tarea.tienda.express;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
/**
 *
 * @author miguelaguas
 */
public class TAREATIENDAEXPRESS {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        List<Double> carrito = new ArrayList<>(); //lista carrito para guardar los precios de los productos

        int opcion; //variable entrera para la opcion del menu
        do { //ciclo do-while para que se repita el menu hasta que se elija la opcion salir
            mostrarMenu(); //se llama al metodo mostrarMenu para que muestre el texto 
            opcion = leerOpcion(sc);
            
            switch (opcion) { //se utiliza switch para las opciones del menu
                case 1:
                    agregarProducto(carrito, sc); //si se elije la opcion 1 llama al metodo agregarProducto
                    break;
                case 2:
                    pagar(carrito, sc); //si se elije la opcion 2 llama al metodo pagar
                    break;
                case 3:
                    System.out.println("Gracias"); //si se elije la opcion 3 que es salir muestra un mensaje y sale del programa.
                    break;
                default:
                    System.out.println("Opcion no es correcta.\n");
            }
        } while (opcion != 3);

        sc.close();
    }
    //Este metodo muestra el menú de opciones
    static void mostrarMenu() {
        System.out.println("\nTIENDA EXPRESS\n");
        System.out.println("1.Agregar producto");
        System.out.println("2.Pagar");
        System.out.println("3.Salir\n");
        System.out.print("Seleccione la opcion: ");
    }
    //Este metodo lee la opcion seleccionada
    static int leerOpcion(Scanner sc) {
        int opcion = sc.nextInt(); //para ingresar una opcion del menu
        sc.nextLine();
        return opcion;
    }
    //Este metodo agrega un producto al carrito de compra
    static void agregarProducto(List<Double> carrito, Scanner sc) {
        System.out.print("Ingrese el nombre del producto: ");
        String nombre = sc.nextLine(); //Para ingresar el nombre de producto

        System.out.print("Ingrese el precio del producto: ");
        double precio = sc.nextDouble(); //para ingresar el precio el producto
        carrito.add(precio); //Agrega el precio al carrito
        System.out.println("El Producto " + nombre + " fue agregado al carrito");
        sc.nextLine();
    }
    //Este metodo calcula el total con impuesto
    static double total(double base, double imp) {
        return base + (base * imp); //Calculo para sumar la base mas el impuesto
    }
    //Este metodo confirma la compra con la ingresando el correo electronico
    static void confirmarCompra(String correo, double total) {
        if (correo.contains("@") && correo.contains(".")) { //se verifica que correo tenga un @ y un . para que sea correcto.
            System.out.println("Compra confirmada: " + correo); //muestra el correo validado
            System.out.println("Total a pagar: $ " + total); //muestra el total que se debe de pagar
            System.out.println("\nREPORTE DE LA COMPRA\n"); //muestra el reporte de la compra
            System.out.println("CorreSystemo: " + correo);
            System.out.println("Valor pagado: $ " + total);
        } else {
            System.out.println("Correo inválido. No se pudo confirmar la compra."); //si el correo no es valido muestra este mensaje
        }
    }
    //Metodo para el pago
    static void pagar(List<Double> carrito, Scanner sc) {
        if (carrito.isEmpty()) { //si el carrito esta vacio muestra un mensaje para que se seleccione la opccion 1
            System.out.println("El carrito esta vacio, seleccione la opcion 1");
            return;
        }
        double suma = 0;
        for (double precio : carrito) { //Recorre todos los precios del carrito y los suma
            suma += precio;
        }
        //Suma el total mas el IVA 15%
        double totalConImp = total(suma, 0.15); //Calcula el total y el impuesto 15% usando el metodo total.
        System.out.println("Subtotal: $" + suma); //muestra el subtotal
        System.out.println("Total con IVA: $" + totalConImp); // muestra el total sumado el impuesto

        System.out.print("Ingrese el correo electronico para confirmar la compra: ");
        String correo = sc.nextLine(); //para ingresar el correo electronico

        confirmarCompra(correo, totalConImp); //se utiliza el metodo confirmarCompra para validar el correo y que muestre el reporte de la compra.
        carrito.clear(); //Limpia el carrito despues de la opcion pagar
    }
}
