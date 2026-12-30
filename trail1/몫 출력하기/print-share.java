public class Main {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        int count = 0;
        while (count < 3) {
            int n = sc.nextInt();
            if (n % 2 != 0) {
                continue;
            }
            System.out.println(n / 2);
            count++;
        }
    }
}