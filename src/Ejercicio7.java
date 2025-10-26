import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingresa la base imponible: ");
        float base = sc.nextFloat();

        System.out.println("Ingresa el porcentaje de IVA: ");
        float iva = sc.nextFloat();

        float total = base + (base * iva / 100);
        System.out.println("El total de la factura es: " + total);
    }
}
