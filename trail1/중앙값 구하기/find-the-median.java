import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int A,B,C;
        A = sc.nextInt();
        B = sc.nextInt();
        C = sc.nextInt();

        if (A>=B&&A<=C || A>=C&&A<=B) {
            System.out.println(A);
        }
        else if (B>=A && B<=C || B>=C && B <= A) {
            System.out.println(B);
        }
        else {
            System.out.println(C);
        }
    }
}