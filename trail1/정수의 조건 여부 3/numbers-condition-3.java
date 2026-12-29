import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        int a;
        Scanner sc = new Scanner(System.in);
        a = sc.nextInt();
        if (a%13==0||a%19==0) {
            System.out.println("True");
        }
        else {
            System.out.println("False");
        }
    }
}