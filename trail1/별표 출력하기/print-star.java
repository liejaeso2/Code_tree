import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int row = 1; row < 2 * n; row++) {
            int stars = n - Math.abs(n - row);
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