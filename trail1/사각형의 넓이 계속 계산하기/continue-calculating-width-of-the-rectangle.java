public class Main {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        while (true) {
            int width = sc.nextInt();
            int height = sc.nextInt();
            String command = sc.next();
            System.out.println(width * height);
            if (command.equals("C")) {
                break;
            }
        }
    }
}