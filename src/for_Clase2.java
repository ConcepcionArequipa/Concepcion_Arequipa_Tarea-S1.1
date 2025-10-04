
import java.util.Scanner;

public class for_Clase2 {
    public static void main(String[] args) {
        Scanner ingreso= new Scanner(System.in);
        System.out.println("Ingrese un numero del usuario: ");
        int numero = ingreso.nextInt();
        System.out.println("Ingrese un numero: ");

        for(int i=1;i<=10;i++){
            System.out.println(numero+" x "+i+" = "+numero*i);
        }
    }
}
