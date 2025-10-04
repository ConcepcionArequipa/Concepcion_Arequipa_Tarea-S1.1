import java.util.Scanner;

public class ejercicio1 {
    public static void main(String[] args) {

        //Registro de los productos de plastico
        System.out.println("######## Registro de inventarios de plastico #########");

        System.out.println("Registro de productos");


        Scanner ingreso = new Scanner(System.in);

        System.out.print("Ingrese el numero de productos que va a registrar:");
        int numero_productos = ingreso.nextInt();

        ingreso.nextLine();

        double stock_total= 0;

        for (int i = 1; i <= numero_productos; i++) {

            System.out.print("Ingrese el nombre del producto: ");
            String nombre=ingreso.nextLine();

            System.out.print("Ingrese el precio unitario del producto: ");
            double precio=ingreso.nextDouble();

            System.out.print( "Ingrese la cantidad del producto: ");
            int cantidad = ingreso.nextInt();

            ingreso.nextLine();

            double stock=cantidad*precio;

            stock_total+=stock;

            System.out.println("Producto: "+nombre);
            System.out.println("Precio: "+precio);
            System.out.println("Cantidad: "+cantidad);
            System.out.println("Stock del producto: $"+stock);

            System.out.println("###########################");

        }

        System.out.println("###########################");
        System.out.println("Valor total de Stock: $"+stock_total);


    }
}
