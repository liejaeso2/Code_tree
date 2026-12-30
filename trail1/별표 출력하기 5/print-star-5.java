public class Main {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        int n = sc.nextInt();
        for (int size = n; size >= 1; size--) {
            for (int group = 0; group < size; group++) {
                if (group > 0) {
                    System.out.print(" ");
                }
                for (int star = 0; star < size; star++) {
                    System.out.print("*");
                }
            }
            System.out.println();
        }
    }
}