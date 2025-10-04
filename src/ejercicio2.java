import java.util.Scanner;

public class ejercicio2 {
    public static void main (String[] args) {
        System.out.println("######## Registro de clientes #######");


        Scanner ingreso= new Scanner(System.in);

        String cedula = "";
        String nombres="";
        String telefono="";
        String email= "";

        for (int i=0; i<1; i++){
            System.out.println("Ingrese la cedula del cliente: ");
            cedula=ingreso.nextLine();
            if (cedula.length()==0){
                System.out.println("Campo invalido, la cedula no puede estar vacia ");
                i--;
            }
        }


        for (int i=0; i<1; i++){
            System.out.println("Ingrese los nombres del cliente: ");
            nombres=ingreso.nextLine();
            if (nombres.length()==0){
                System.out.println("Campo invalido, el nombre no puede estar vacio ");
                i--;
            }
        }


        for (int i=0; i<1; i++){
            System.out.println("Ingrese el numero de telefono del cliente: ");
            telefono=ingreso.nextLine();
            if(telefono.length()==0){
                System.out.println("Campo invalido, el telefono no puede estar vacio");
                i--;
            }
        }

        for (int i=0; i<1; i++){
            System.out.println("Ingrese el email del cliente: ");
            email=ingreso.nextLine();
            if (email.length()==0){
                System.out.println("Campo invalido, el email no puede estar vacio");
                i--;
            }
        }

        System.out.println("########## FICHA DE CLIENTES ######### ");
        System.out.println("Numero de cedula: "+cedula);
        System.out.println("Nombres del cliente: "+nombres);
        System.out.println("Telefono: "+telefono);
        System.out.println("Email: "+email);


    }
}
