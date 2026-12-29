import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        String num = sc.nextLine();
        if(num.equals("S")) {
            System.out.println("Superior");
        }
        else if(num.equals("A")) {
            System.out.println("Excellent");
        }
        else if(num.equals("B")) {
            System.out.println("Good");
        }
        else if(num.equals("C")) {
            System.out.println("Usually");
        }
        else if(num.equals("D")) {
            System.out.println("Effort");
        }
        else {
            System.out.println("Failure");
        }
    }
}