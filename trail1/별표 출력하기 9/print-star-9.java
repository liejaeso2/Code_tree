import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int i;
        for(int row=1; row<=n; row++) {
            for(i=1; i<=n-row; i++) {
                System.out.print("  ");

            }
            for(int col=1; col<=2*row-1; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}