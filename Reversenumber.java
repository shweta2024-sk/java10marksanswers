package SMK;

public class Reversenumber {
    public static void main(String[] args) {
        // Check if argument is provided
        if (args.length == 0) {
            System.out.println("Please provide a number as command line argument.");
            return;
        }

        int num = Integer.parseInt(args[0]);  // convert argument to integer
        int rev = 0;

        while (num != 0) {
            rev = rev * 10 + num % 10;
            num = num / 10;
        }

        System.out.println("Reversed Number: " + rev);
    }
}
