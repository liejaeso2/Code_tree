import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new java.util.Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 1; ; i++) {
            n /= i;
            if (n <= 1) {
                System.out.println(i);
                break;
            }
        }
    }
}