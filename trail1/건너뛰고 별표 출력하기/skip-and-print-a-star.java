public class Main {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        int n = sc.nextInt();
        for (int row = 1; row < 2 * n; row++) {
            if (row > 1) {
                System.out.println();
            }
            int stars = n - Math.abs(n - row);
            for (int col = 0; col < stars; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}