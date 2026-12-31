import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] names = {"John", "Tom", "Paul", "Sam"};
        while (true) {
            int number = sc.nextInt();
            if (number < 1 || number > 4) {
                System.out.println("Vacancy");
                break;
            }
            System.out.println(names[number - 1]);
        }
    }
}