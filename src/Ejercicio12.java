import java.util.Scanner;

public class Ejercicio12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce la nota del primer examen: ");
        float primerexamen = sc.nextFloat();

        System.out.println("¿Qué nota quieres sacar en el trimestre? ");
        float nota = sc.nextFloat();

        float Resultao = (nota - (primerexamen * 0.4f)) / 0.6f;

        System.out.println("Para tener un " + nota + " en el trimestre necesitas sacar un " + Resultao + " en el segundo examen");
    }
}
