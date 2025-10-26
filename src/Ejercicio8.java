import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingresa las horas trabajadas: ");
        float horas = sc.nextFloat();

        float salario = horas * 12;
        System.out.println("El salario semanal es: " + salario + " euros");
    }
}
