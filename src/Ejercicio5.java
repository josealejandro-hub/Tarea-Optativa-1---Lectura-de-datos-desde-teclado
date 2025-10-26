import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingresa la base del rectangulo: ");
        float base = sc.nextFloat();

        System.out.println("Ingresa la altura del rectangulo: ");
        float altura = sc.nextFloat();

        float area = base * altura;
        System.out.println("El area del rectangulo es: " + area);
    }
}
