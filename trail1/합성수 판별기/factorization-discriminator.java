public class Main {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        int n = sc.nextInt();
        boolean composite = false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                composite = true;
                break;
            }
        }
        System.out.println(composite ? "C" : "N");
    }
}