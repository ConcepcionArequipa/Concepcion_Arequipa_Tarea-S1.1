
import java.util.Scanner;

public class ejercicio3 {
    public static void main(String[] args) {
        System.out.println("######## Requisitos para el cuartel ########");

        Scanner ingreso= new Scanner(System.in);


        System.out.println("Ingrese su edad: ");
        int edad= ingreso.nextInt();

        System.out.println("Ingrese su altura: ");
        double altura= ingreso.nextDouble();

        if (edad>= 18  && altura>=1.60){
            System.out.println("Cumple con los requisitos para el cuartel");
        }
        else {
            System.out.println("No cumple con los requisitos para el cuartel");
        }

    }
}
