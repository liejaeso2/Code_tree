import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int temp = 2 * n - 1;                     // 첫 줄의 별 개수

        for (int row = 1; row <= n; row++) {
            // 공백: 두 칸씩 row-1번
            for (int i = 1; i < row; i++) {
                System.out.print("  ");
            }
            // 별: temp개
            for (int col = 1; col <= temp; col++) {
                System.out.print("* ");
            }
            System.out.println();
            temp -= 2;                            // 다음 줄은 별 2개 감소
        }
    }
}