public class FibonacciSeries {
    public static void printFibonacci(int count) {
        int a = 0, b = 1;
        System.out.print(a + " " + b);
        for (int i = 2; i < count; i++) {
            int c = a + b;
            System.out.print(" " + c);
            a = b;
            b = c;
        }
    }
    public static void main(String[] args) {
        printFibonacci(7);
    }
}
