import java.util.Scanner;

public class ByteLevelSwapper {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        int b1 = (num >> 24) & 0xFF;
        int b2 = (num >> 16) & 0xFF;
        int b3 = (num >> 8) & 0xFF;
        int b4 = num & 0xFF;

        int result = (b4 << 24) | (b3 << 16) | (b2 << 8) | b1;
        System.out.println(result);
    }
}