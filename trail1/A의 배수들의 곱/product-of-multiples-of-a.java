import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int product = 1;
        for (int i = a; i <= b; i += a) {
            product *= i;
        }
        System.out.println(product);
    }
}