public class Main {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        int count = 0;
        int sum = 0;
        while (true) {
            int age = sc.nextInt();
            if (age < 20 || age >= 30) {
                break;
            }
            sum += age;
            count++;
        }
        System.out.printf("%.2f%n", (double) sum / count);
    }
}