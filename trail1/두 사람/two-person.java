import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int f_age = sc.nextInt();
        String f_sex = sc.next();
        int s_age = sc.nextInt();
        String s_sex = sc.next();

        if ((f_age >= 19 && f_sex.equals("M")) || (s_age >= 19 && s_sex.equals("M"))) {
            System.out.println(1);
        }
        else {
            System.out.println(0);
        }
    }
}