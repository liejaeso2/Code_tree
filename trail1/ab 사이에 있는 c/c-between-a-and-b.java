public class Main {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        boolean found = false;
        for (int i = a; i <= b; i++) {
            if (i % c == 0) {
                found = true;
                break;
            }
        }
        System.out.println(found ? "YES" : "NO");
    }
}