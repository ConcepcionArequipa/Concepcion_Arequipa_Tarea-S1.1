import java.util.Scanner;

public class Ejercicio1_Clase2 {
        public static void main(String[] args) {

            String usuario= "concepcion.16";
            String clave = "123456@78";
            Scanner ingreso= new Scanner(System.in);


            System.out.println("## MENU ##");
            System.out.println("1. Login con while(true)\n2.Tabla de multiplicar con for");
            System.out.println("Ingrese la opcion: ");
            int opcion = ingreso.nextInt();
            ingreso.nextLine();
            switch (opcion){
                case 1:
                    // Use de while(True) para el ingreso de login

                    while(true){
                        System.out.println("Ingrese el usuario:");
                        String usuario_ingreso = ingreso.nextLine();
                        System.out.println("Ingrese la clave de ingreso: ");
                        String clave_ingreso = ingreso.nextLine();

                        // Uso de if - else para la validacion de credenciales
                        if (usuario_ingreso.equals(usuario) && clave_ingreso.equals(clave)) {

                            System.out.println("El usuario es correcto. Bienvenido al sistema.");
                            break;
                        }
                        else {System.out.println("Lo sentimos su usuario o clave es incorrecta.");}

                    }
                    break;
                case 2:
                    // Uso del for para crear una tabla de multiplicar hasta el 10
                    System.out.println("Ingrese un numero: ");
                    int numero = ingreso.nextInt();

                    for(int i=1;i<=10;i++){
                        System.out.println(numero+" x "+i+" = "+numero*i);
                    }
                    break;

            }
            }

}
