import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        int a,b,c;
        Scanner sc = new Scanner(System.in);
        a = sc.nextInt();
        b = sc.nextInt();
        c = sc.nextInt();

        if (a >= b && a >= c) {
            System.out.println(a);
        }
        else if(b >= c && b >= a) {
            System.out.println(b);
        }
        else if (c >= b && c >= a) {
            System.out.println(c);
        }
        else {

        }
    }
}