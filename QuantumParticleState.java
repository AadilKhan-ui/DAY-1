import java.util.Scanner;

public class QuantumParticleState {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long num = sc.nextLong();

        System.out.println("4th bit: " + ((num >> 4) & 1));
        System.out.println("16th bit: " + ((num >> 16) & 1));
        System.out.println("32nd bit: " + ((num >> 32) & 1));
    }
}