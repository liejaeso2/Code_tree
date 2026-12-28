import java.util.Scanner;
import java.util.Arrays;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        String [] arr = str.split("-");
        System.out.println(arr[0] + "-" + arr[2] + "-" + arr[1]);
        
    }
}