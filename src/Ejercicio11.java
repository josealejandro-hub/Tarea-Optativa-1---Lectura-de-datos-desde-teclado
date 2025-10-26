import java.util.Scanner;

public class Ejercicio11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingresa el tamaño en kb: ");
        float kb = sc.nextFloat();

        float Resultao = kb / 1024;

        System.out.println(kb + "KB equivale a " + Resultao + " MB.");
    }
}
