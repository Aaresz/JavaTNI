import javax.swing.*;
import java.util.Scanner;

public class Lab205 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int minutes_in = Integer.parseInt(JOptionPane.showInputDialog("Input minutes:"));

        int hour = minutes_in / 60;
        int minute = minutes_in % 60;

        JOptionPane.showMessageDialog(null,
                minutes_in + " minutes is " + hour + " hour " + minute + " minute");
    }
}
