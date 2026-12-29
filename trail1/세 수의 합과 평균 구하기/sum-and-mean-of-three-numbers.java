import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write you code here.
        Scanner sc = new Scanner(System.in);
        int A,B,C;

        A = sc.nextInt();
        B = sc.nextInt();
        C = sc.nextInt();

        int sum = A + B + C;
        int mean =(A + B + C) / 3;
        System.out.printf("%d\n%d",sum,mean);
    }
}