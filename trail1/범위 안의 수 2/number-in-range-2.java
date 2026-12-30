import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        int count = 0;
        for (int i = 0; i < 10; i++) {
            int number = sc.nextInt();
            if (number >= 0 && number <= 200) {
                sum += number;
                count++;
            }
        }
        System.out.printf("%d %.1f%n", sum, (double) sum / count);
    }
}