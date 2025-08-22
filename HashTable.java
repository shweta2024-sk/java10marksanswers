package SMK;
import java.util.*;

public class HashTable{

    public static void main(String[] args) {
        // Create a HashTable
        Hashtable<String, Integer> emp = new Hashtable<>();

        // Add employee details
        emp.put("Amit", 50000);
        emp.put("Sneha", 60000);
        emp.put("Ravi", 55000);
        emp.put("Priya", 65000);

        // Display the hashTable
        System.out.println("Employee Details:");
        for (Map.Entry<String, Integer> e : emp.entrySet()) {
            System.out.println("Name: " + e.getKey() + ", Salary: " + e.getValue());
        }
    }
}
