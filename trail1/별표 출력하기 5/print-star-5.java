import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int row = n; row >= 1; row--) {
            for(int col =0; col < row*row; col++) {
                if(col >0 && col % row == 0) {
                    System.out.print(" ");
                }
                System.out.print("*");
            }
            System.out.println();
        }

        }
}