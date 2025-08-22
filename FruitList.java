package SMK;
import java.util.*;

public class FruitList {
    public static void main(String[] args) {
        // Create LinkedList
        LinkedList<String> fruits = new LinkedList<>();

        // Add fruit names
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Guava");
        fruits.add("Orange");

        // Display using Iterator
        System.out.println("Fruits in the LinkedList:");
        Iterator<String> itr = fruits.iterator();
        while (itr.hasNext()) {
            System.out.println(itr.next());
        }
    }
}
