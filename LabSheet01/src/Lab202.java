import java.util.Scanner;

public class Lab202 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number 1: ");
        double num_1 = scanner.nextDouble();
        System.out.print("Enter number 2: ");
        double num_2 = scanner.nextDouble();

        double sum = num_1 + num_2;
        double sub = num_1 - num_2;
        double mul = num_1 * num_2;
        double div = num_1 / num_2;
        double mod = num_1 % num_2;

        System.out.println("\nSummation = " + sum);
        System.out.println("Subtraction = " + sub);
        System.out.println("Multiplication = " + mul);
        System.out.println("Division = " + div);
        System.out.println("Modulus = " + mod);


    }
}
