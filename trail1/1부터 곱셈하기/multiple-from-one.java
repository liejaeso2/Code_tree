import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new java.util.Scanner(System.in);
        int n = sc.nextInt();
        int product = 1;
        for (int i = 1; i <= 10; i++) {
            product *= i;
            if (product >= n) {
                System.out.println(i);
                break;
            }
        }
    }
}