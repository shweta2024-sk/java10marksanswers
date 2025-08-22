package SMK;
import java.util.*;

public class Collectionframework {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // TreeSet stores unique elements in sorted order
        TreeSet<Integer> set = new TreeSet<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter " + n + " integers:");
        for (int i = 0; i < n; i++) {
            set.add(sc.nextInt());   // duplicates automatically ignored
        }

        // Display sorted elements
        System.out.println("Sorted elements (no duplicates): " + set);

        // Search for a particular element
        System.out.print("Enter element to search: ");
        int key = sc.nextInt();
        if (set.contains(key)) {
            System.out.println(key + " found in collection.");
        } else {
            System.out.println(key + " not found in collection.");
        }
    }
}
