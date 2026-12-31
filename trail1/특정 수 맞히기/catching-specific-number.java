import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            int guess = sc.nextInt();
            if (guess == 25) {
                System.out.println("Good");
                break;
            }
            if (guess < 25) {
                System.out.println("Higher");
            } else {
                System.out.println("Lower");
            }
        }
    }
}