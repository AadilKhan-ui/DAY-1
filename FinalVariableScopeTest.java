public class FinalVariableScopeTest {
    public static void main(String[] args) {
        final int x = 10;
        // x = 20;  // Compilation Error if uncommented
        System.out.println(x);
    }
}
