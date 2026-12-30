import java.util.Base64;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int A, B;
        A = sc.nextInt();
        B = sc.nextInt();
        for(int i=A; i<=B;) {
            if(i % 2 == 1) {
                System.out.print(i+" ");
                i *= 2;
            }
            else {
                System.out.print(i+" ");
                i+=3;
            }
        }
    }
}