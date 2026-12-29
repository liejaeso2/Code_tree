import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int test = sc.nextInt();
        String b = test == 100 ? "pass":"failure";
        System.out.println(b);
    }
}