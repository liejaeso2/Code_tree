import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean allMultiples = true;
        for (int i = 0; i < 5; i++) {
            int number = sc.nextInt();
            if (number % 3 != 0) {
                allMultiples = false;
                break;
            }
        }
        System.out.println(allMultiples ? 1 : 0);
    }
}