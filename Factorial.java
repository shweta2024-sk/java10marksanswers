package SMK;

import java.util.Scanner;
public class Factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter a number: ");
            int n = sc.nextInt();
            if (n == 0)
                throw new NumberIsZero("Number is 0");
            
            int fact = 1;
            for (int i = 1; i <= n; i++) {
                fact *= i;
            }
            System.out.println("Factorial of " + n + " = " + fact);
        } catch (NumberIsZero e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}
