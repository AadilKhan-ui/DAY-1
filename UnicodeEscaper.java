import java.util.Scanner;

public class UnicodeEscaper {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();

        for (char c : input.toCharArray()) {
            System.out.print(String.format("\\u%04x", (int) c));
        }
    }
}