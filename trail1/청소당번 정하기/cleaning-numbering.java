import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.0일 기준 2일마다 교실청소 3일마다 복도청소 12일마다 화장실 청소 if 날짜 겹쳐 주기가 더 긴걸로 ㄱㄱ
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int cnt_2,cnt_3,cnt_12;
        cnt_2=0;
        cnt_3=0;
        cnt_12=0;
        for(int i =1; i<=n; i++) {
            if (i%2==0 && i%3 != 0 && i%12 !=0) {
                cnt_2++;               
            }
            else if(i%3 ==0 && i%12 != 0) {
                cnt_3++;
            }
            else if(i%12==0) {
                cnt_12++;
            }
            else{
            }
        }
        System.out.print(cnt_2 +" "+ cnt_3+" "+cnt_12);
    }

}