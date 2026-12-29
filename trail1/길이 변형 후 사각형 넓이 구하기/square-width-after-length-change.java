import java.util.Scanner;
import java.util.Arrays;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int x, y;
        x = sc.nextInt();
        y = sc.nextInt();
        
        x = x + 8;
        y = y * 3;

        System.out.printf("%d\n%d\n%d", x,y,x*y);
    }
}