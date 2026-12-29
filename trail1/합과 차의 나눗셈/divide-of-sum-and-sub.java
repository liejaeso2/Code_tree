import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc =new Scanner(System.in);

        int a,b;
        a = sc.nextInt();
        b = sc.nextInt();
        int temp = a;
        a+=b;
        b = temp -b;
        double result_1 = (double) a/b;

        System.out.printf("%.2f", result_1);
        

        



    }
}