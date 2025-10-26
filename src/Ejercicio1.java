import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingresa dos numeros: ");
        int numero1 = sc.nextInt();
        int numero2 = sc.nextInt();

        int multi = numero1 * numero2;

        System.out.println("La multiplicación es: " + multi);

    }
}