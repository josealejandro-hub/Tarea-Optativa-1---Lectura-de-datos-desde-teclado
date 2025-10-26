import java.util.Scanner;
public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingresa dos numeros: ");
        int numero1 = sc.nextInt();
        int numero2 = sc.nextInt();

        int suma = numero1 + numero2;
        System.out.println("Suma: " + suma);

        int resta = numero1 - numero2;
        System.out.println("Resta: " + resta);

        int multiplicacion = numero1 * numero2;
        System.out.println("Multiplicación: " + multiplicacion);

        float division = (float) numero1 / numero2;
        System.out.println("División: " + division);
    }
}
