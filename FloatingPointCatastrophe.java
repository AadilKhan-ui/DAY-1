public class FloatingPointCatastrophe {
    public static void main(String[] args) {
        double sum = 0.0;

        for (int i = 0; i < 10; i++) {
            sum += 0.1;
        }

        double direct = 0.1 * 10;

        System.out.println("Loop sum: " + sum);
        System.out.println("Direct multiply: " + direct);
    }
}