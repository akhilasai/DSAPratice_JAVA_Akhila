import java.util.Scanner;

public class NumberPalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int original = sc.nextInt();

        int number = original;
        int reversed = 0;

        while (number > 0) {
            int digit = number % 10;
            System.out.println(digit );
            reversed = (reversed * 10) + digit;
            System.out.println(reversed );
            number /= 10;
            System.out.println(number);
        }

        if (original == reversed) {
            System.out.println("✅ It is a palindrome.");
        } else {
            System.out.println("❌ It is not a palindrome.");
        }
    }
}
