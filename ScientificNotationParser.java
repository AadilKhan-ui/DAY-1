import java.math.BigDecimal;
import java.util.Scanner;

public class ScientificNotationParser {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.next();

        BigDecimal num = new BigDecimal(input);
        System.out.println(num.toPlainString());
    }
}