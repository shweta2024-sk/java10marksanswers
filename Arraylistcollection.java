package SMK;  

import java.util.ArrayList;
import java.util.Scanner;

public class Arraylistcollection {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();

       
        System.out.print("Enter how many integers you want to input: ");
        int n = sc.nextInt();

        
        for (int i = 1; i <= n; i++) {
            System.out.print("Enter integer " + i + ": ");
            int num = sc.nextInt();
            numbers.add(num);
        }

        
        System.out.println("\nElements in the ArrayList:");
        for (int num : numbers) {
            System.out.println(num);
        }

        sc.close();
 

	}

}
