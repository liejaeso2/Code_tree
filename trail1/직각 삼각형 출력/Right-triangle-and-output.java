public class Main {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        int n = sc.nextInt();
        for (int row = 1; row <= n; row++) {
            for (int col = 0; col < 2 * row - 1; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}