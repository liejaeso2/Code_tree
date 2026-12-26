public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        int a = 5;
        int b = 6;
        int c = 7;
        int temp_1 = a;
        int temp_2 = b;
        int temp_3 = c;
        b = a;
        c = temp_2;
        a = temp_3;
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);

    }
}