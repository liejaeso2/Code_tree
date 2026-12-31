import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int row = 1; row <= 2*n; row++) {
            
            for(int col =1; col <=n; col++) {
                System.out.print("*");
            }
            System.out.println();
            
            if ( row % n == 0) {
                System.out.print("\n");
        }
            
        }

    }
}