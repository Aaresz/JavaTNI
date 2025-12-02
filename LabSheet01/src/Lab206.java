import javax.swing.*;
import java.text.DecimalFormat;
import java.util.Scanner;

public class Lab206 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DecimalFormat frm = new DecimalFormat("#,###.00");
        final double PRICE_PER_PERSON = 299;

        int customer = Integer.parseInt(JOptionPane.showInputDialog("How many customer?"));

        double price = PRICE_PER_PERSON * customer;
        double net = price + (price * 0.07);

        double discount = Integer.parseInt(JOptionPane.showInputDialog("Price with NET is " + frm.format(net) + " baht." +
                "\nHow much of discount " + "(" + "%" + ")" + " on your coupon?"));

        double discount_total = net * (discount / 100);
        double price_after = net - discount_total;

        double paid = Integer.parseInt(JOptionPane.showInputDialog("Total price is " + frm.format(price_after) + " baht." +
                "\nEnter the amount the customer paid:"));

        double change = paid - price_after;

        JOptionPane.showMessageDialog(null,
                "Total price is " + frm.format(price_after) + " baht." +
                "\nCustomer paid " + frm.format(paid) + " baht." +
                "\nGet change " + frm.format(change) + " baht.");
    }
}
