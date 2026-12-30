import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String temp = "";
        for (int i =1; i<=8; i++) {
            temp += str;
            if(i == 8) {
                System.out.print(temp);
            }
        }

    }
}