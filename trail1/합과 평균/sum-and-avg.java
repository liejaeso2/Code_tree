import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int A,B;
        A = sc.nextInt();
        B = sc.nextInt();
        int temp = A;
        A+=B;
        double mean =(double)(temp + B) / 2;

        System.out.println(A + " " + mean);

    }
}