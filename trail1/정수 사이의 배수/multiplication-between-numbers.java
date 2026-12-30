import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int A, B;
        A = sc.nextInt();
        B = sc.nextInt();
        int temp = 0;
        int cnt = 0;
        for(int i = A; i <= B ; i++) {
            if(i%5==0 || i%7==0) {
               temp= temp+i;
               cnt++;
               
            }
            if(i==B) {
                double mean = (double)temp/cnt;
                System.out.printf("%d %.1f\n", temp, mean);
            }
        }
        
    }
}