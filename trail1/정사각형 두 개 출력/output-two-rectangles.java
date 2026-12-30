public class Main {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        int n = sc.nextInt();
        for (int square = 0; square < 2; square++) {
            if (square == 1) {
                System.out.println();
            }
            for (int row = 0; row < n; row++) {
                for (int col = 0; col < n; col++) {
                    System.out.print("*");
                }
                System.out.println();
            }
        }
    }
}