import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingresa tus euros: ");
        float euros = sc.nextFloat();

        float resultao = euros * 166.386f;

        System.out.println("De " + euros + " euros a pesetas queda: " + resultao);

    }
}

