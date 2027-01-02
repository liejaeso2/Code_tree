import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int temp = 0;
        int tmp = n;

        // 위쪽: n줄
        for (int row = 1; row <= n; row++) {
            for (int i = 1; i <= tmp - 1; i++) {
                System.out.print(" ");
            }
            for (int col = 1; col <= 2 * temp + 1; col++) {
                System.out.print("*");
            }
            System.out.println();
            temp++;
            tmp--;
        }

        // 아래쪽: n-1줄
        temp = n - 2;
        tmp = 2;
        for (int row = 1; row <= n - 1; row++) {
            for (int i = 1; i <= tmp - 1; i++) {
                System.out.print(" ");
            }
            for (int col = 1; col <= 2 * temp + 1; col++) {
                System.out.print("*");
            }
            System.out.println();
            temp--;
            tmp++;
        }
    }
}