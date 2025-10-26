import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingresa la base del triangulo: ");
        float base = sc.nextFloat();

        System.out.println("Ingresa la altura del triangulo: ");
        float altura = sc.nextFloat();

        float area = (base * altura) / 2;
        System.out.println("El area del triangulo es: " + area);

    }

}
