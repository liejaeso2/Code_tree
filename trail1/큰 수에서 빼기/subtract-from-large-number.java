import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int A,B;
        A = sc.nextInt();
        B = sc.nextInt();
        if (A>B) {
            A-=B;
            System.out.println(A);
        }
        else {
            B-=A;
            System.out.println(B);

        }
    }
}