import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int A, N;
        N = sc.nextInt();
        A = sc.nextInt();
        int i = 1;
        int temp = N;
        while(i<=A) {
            temp= temp + A;
            System.out.println(temp);
            i++;

        }
    }
}