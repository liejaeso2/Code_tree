import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner a = new Scanner(System.in);
        double ft = a.nextDouble();
        double result = ft * 30.48;
        System.out.printf("%.1f", result);

    }
}