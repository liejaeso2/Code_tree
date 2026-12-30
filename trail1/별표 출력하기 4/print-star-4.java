public class Main {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        int n = sc.nextInt();
        for (int row = 1; row < 2 * n; row++) {
            int stars = Math.abs(n - row) + 1;
            for (int col = 0; col < stars; col++) {
                if (col > 0) {
                    System.out.print(" ");
                }
                System.out.print("*");
            }
            System.out.println();
        }
    }
}