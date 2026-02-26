import java.math.BigInteger;
import java.util.Scanner;

public class GalacticPopulationCounter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        BigInteger p1 = new BigInteger(sc.next());
        BigInteger p2 = new BigInteger(sc.next());
        BigInteger p3 = new BigInteger(sc.next());

        BigInteger total = p1.add(p2).add(p3);
        System.out.println("Total Population: " + total);
    }
}