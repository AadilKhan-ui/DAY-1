import java.util.Scanner;

public class TimeDeltaCalculator {
    public static int toSeconds(String t) {
        String[] parts = t.split(":");
        return Integer.parseInt(parts[0]) * 3600 +
               Integer.parseInt(parts[1]) * 60 +
               Integer.parseInt(parts[2]);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String t1 = sc.next();
        String t2 = sc.next();

        int diff = Math.abs(toSeconds(t1) - toSeconds(t2));
        System.out.println("Difference in seconds: " + diff);
    }
}
