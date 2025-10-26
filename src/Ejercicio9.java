import java.util.Scanner;

public class Ejercicio9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingresa el radio del cono: ");
        float radio = sc.nextFloat();

        System.out.println("Ingresa la altura del cono: ");
        float altura = sc.nextFloat();

        float volumen = (float) (Math.PI * radio * radio * altura / 3);
        System.out.println("El volumen del cono es: " + volumen);

    }

}
