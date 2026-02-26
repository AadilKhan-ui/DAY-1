import java.util.Scanner;

public class DelimitedDataExtraction {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        //name|| 78||city
        String[] parts = input.split("\\|\\|");

        System.out.println("Name: " + parts[0]);
        System.out.println("Age: " + parts[1]);
        System.out.println("City: " + parts[2]);
    }
}