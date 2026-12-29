import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner (System.in);
        int n = sc.nextInt();
        if (n%2 ==1) {
            if (n == 9 || n == 11) {
                System.out.println(30);
            }
            else {
            System.out.println(31);
            }
        }
        if (n%2 ==0) {
            if (n==2) {
                System.out.println(28);
            }
            else if(n<=6) {
                System.out.println(30);
            }
            else {
                System.out.println(31);
            }
        }
    }
}