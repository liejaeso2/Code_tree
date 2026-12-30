public class Main {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        String[] names = {"John", "Tom", "Paul", "Sam"};
        while (true) {
            int number = sc.nextInt();
            if (number < 1 || number > 4) {
                System.out.println("Vacancy");
                break;
            }
            System.out.println(names[number - 1]);
        }
    }
}