import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int temp = 0;
        for (int i = 1; i<= n; i++) {
            int a = sc.nextInt();
            if(a%2==1 && a%3 ==0) {
                temp = temp+a;
            }
            if(i==n) {
                System.out.print(temp);
            }
        }

    }
}