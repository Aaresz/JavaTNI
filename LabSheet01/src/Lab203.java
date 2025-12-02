import java.text.DecimalFormat;
import java.util.Scanner;

public class Lab203 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DecimalFormat frm = new DecimalFormat("#,###.00");

        System.out.print("Enter product id  : ");
        String product_id = scanner.next();
        System.out.print("Enter product name: ");
        String product_name = scanner.next();
        scanner.nextLine();
        System.out.print("Enter product item: ");
        int product_item = scanner.nextInt();
        System.out.print("Enter price per piece: ");
        double price_per_piece = scanner.nextDouble();

        double total = product_item * price_per_piece;

        System.out.print("----------------------------------");
        System.out.print("\nProduct name: " + product_name + "(" + product_id + ")");
        System.out.print("\nProduct item: " + product_item + "(" + price_per_piece + "baht/piece"+ ")");
        System.out.print("\nTotal price : " + frm.format(total) + "baht");
    }
}
