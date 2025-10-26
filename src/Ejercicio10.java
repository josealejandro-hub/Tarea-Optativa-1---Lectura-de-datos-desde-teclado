import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingresa el tamaño en mb: ");
        float mb = sc.nextFloat();

        float Resultao = mb * 1024;

        System.out.println(mb + "MB equivale a " + Resultao + " KB.");
    }
}
