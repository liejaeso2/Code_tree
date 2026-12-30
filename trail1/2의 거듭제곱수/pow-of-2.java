public class Main {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        int n = sc.nextInt();
        int exponent = 0;
        while (n > 1) {
            n /= 2;
            exponent++;
        }
        System.out.println(exponent);
    }
}