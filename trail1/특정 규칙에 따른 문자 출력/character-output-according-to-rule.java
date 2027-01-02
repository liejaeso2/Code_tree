import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int temp = 1;
        int tmp = n-1;
        for(int a=1; a<=n; a++) {
            for(int c=1; c<=tmp; c++) {
                System.out.print("  ");
            }
            for(int b=1; b<=temp; b++) {
                System.out.print("@ ");

            }
            tmp--;
            temp++;
            System.out.println();

        }
        temp-=2;
        for (int a=1; a<=n-1; a++) {
            for(int b=1; b<=temp; b++) {
                System.out.print("@ ");
            }

            temp--;
            System.out.println();

        }
    }
}