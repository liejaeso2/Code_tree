import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        float eye_1 = sc.nextFloat();
        float eye_2 = sc.nextFloat();
        
        if (eye_1 >= 1.0 && eye_2 >= 1.0) {
            System.out.println("High");
        } else if (eye_1 >= 0.5 && eye_2 >= 0.5) {
            System.out.println("Middle");
        } else {
            System.out.println("Low");
        }
        
        sc.close();
    }
}