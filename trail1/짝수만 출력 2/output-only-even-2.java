import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int B,A;
        B = sc.nextInt();
        A = sc.nextInt();
        int i = B;
        while(i>=A) {
            System.out.print(i+ " ");
            i-=2;
        }
    }
}