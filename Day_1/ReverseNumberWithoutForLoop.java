//REverse number 1
import java.util.*;

class ReverseNumberWithoutForLoop {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Reverse 3 digit number without using loop
        System.out.println("Enter a 3-Digit number");
        int num = sc.nextInt();

        int rev = 0;

        int rem = num % 10;
        rev = rev * 10 + rem;
        num = num / 10;

        rem = num % 10;
        rev = rev * 10 + rem;
        num = num / 10;

        rem = num % 10;
        rev = rev * 10 + rem;

        System.out.println("Reversed Number = " + rev);

        sc.close();
    }
}