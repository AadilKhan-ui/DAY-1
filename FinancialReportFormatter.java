import java.util.Scanner;

public class FinancialReportFormatter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String name = sc.nextLine();
        double price = sc.nextDouble();
        int qty = sc.nextInt();

        System.out.printf("%-15s | %10.2f | %5d\n", name, price, qty);
    }
}