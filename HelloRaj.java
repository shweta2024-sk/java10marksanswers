package SMK;
import java.util.Scanner;

public class HelloRaj {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        
        String upperName = name.toUpperCase();

        System.out.println("Hello, " + upperName + ", nice to meet you!");

        sc.close();
    }
}
