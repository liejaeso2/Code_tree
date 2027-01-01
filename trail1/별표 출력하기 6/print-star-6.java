import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int temp = n;

        for (int row = 1; row <= n; row++) {
            if (row > 1) {
                for (int i = 1; i <= row - 1; i++) {
                    System.out.print("  ");
                }
            }
            for (int col = 1; col <= 2 * temp - 1; col++) {
                System.out.print("* ");
            }
            System.out.println();
            temp -= 1;
        }
        int tmp = 3;
        temp = n - 2; // 공백 개수를 다시 설정

        for (int row = 1; row <= n - 1; row++) {
            for (int i = 1; i <= temp; i++) {
                System.out.print("  ");
            }
            for (int col = 1; col <= tmp; col++) {
                System.out.print("* ");
            }
            System.out.println();
            temp -= 1; // 한 줄이 끝난 뒤 변경
            tmp += 2;
        }
    }
}
