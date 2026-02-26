public class VariableShadowingPuzzle {
    public static void main(String[] args) {
        int x = 10;

        {
            int x2 = 20; // cannot use same name x here
            System.out.println(x2);
        }

        System.out.println(x);
    }
}