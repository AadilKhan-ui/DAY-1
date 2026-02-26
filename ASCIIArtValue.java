import java.util.Scanner;

public class ASCIIArtValue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum = 0;

        while (true) {
            String line = sc.nextLine();
            if (line.equals("END"))
                break;

            for (char c : line.toCharArray())
                sum += (int) c;
        }

        System.out.println("ASCII Sum: " + sum);
    }
}
