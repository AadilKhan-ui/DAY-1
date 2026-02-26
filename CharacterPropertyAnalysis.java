import java.util.Scanner;

public class CharacterPropertyAnalysis {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch = sc.next().charAt(0);

        if (Character.isLetter(ch)) {
            System.out.println("Letter");
            if (Character.isUpperCase(ch))
                System.out.println("Uppercase");
            else
                System.out.println("Lowercase");
        } else if (Character.isDigit(ch))
            System.out.println("Digit");
        else if (Character.isWhitespace(ch))
            System.out.println("Whitespace");
        else
            System.out.println("Symbol");
    }
}