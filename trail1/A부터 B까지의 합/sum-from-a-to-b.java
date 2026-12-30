import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int A,B;
        A = sc.nextInt();
        B = sc.nextInt();
        int temp = 0;
        for(int i =A; i<=B; i++) {
            temp = temp+i;
            if(i==B) {
                System.out.print(temp);
            }
        }
        
    }
}