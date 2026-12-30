import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int n,n1;
        n = sc.nextInt();
        for(int i = n; i>=1; i--) {
            n1=sc.nextInt();
            if(n1%2==1 && n1%3==0) {
            System.out.println(n1);
            }
        }
 

    }
}