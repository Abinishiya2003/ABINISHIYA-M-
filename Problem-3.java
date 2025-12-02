public class Main {
    public static void main(String[] args) {
        int a = 8;
        int count;

        if (a % 2 == 0) {
            count = a - 1;
        } else {
            count = a;
        }

        for (int i = 1; i <= count * 2; i += 2) {
            System.out.print(i + " ");
        }
    }
}