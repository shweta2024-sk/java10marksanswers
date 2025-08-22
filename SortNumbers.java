package SMK;
import java.util.Arrays;

public class SortNumbers {
    public static void main(String[] args) {
        if (args.length < 3) {
            System.out.println("Please provide 3 numbers as command line arguments.");
            return;
        }

        // Store numbers into an array
        int[] arr = new int[3];
        for (int i = 0; i < 3; i++) {
            arr[i] = Integer.parseInt(args[i]);
        }

        // Sort array
        Arrays.sort(arr);

        // Display sorted numbers
        System.out.println("Numbers in sorted order:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
