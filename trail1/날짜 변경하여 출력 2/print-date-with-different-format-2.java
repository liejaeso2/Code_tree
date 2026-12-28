import java.util.Scanner;
import java.util.Arrays;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String [] arr1 = s.split("-");
        int a = Integer.parseInt(arr1[2]);
        int b = Integer.parseInt(arr1[1]);
        int c = Integer.parseInt(arr1[0]);

        System.out.println(arr1[2] + "." + arr1[0] + "." + arr1[1]);


    }
}