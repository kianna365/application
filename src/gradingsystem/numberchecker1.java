package gradingsystem;

import java.util.Scanner;

public class numberchecker1 {
    
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        if (number == 0) {
            System.out.println("\nInputted number Zero");
        } else if (number % 2 == 0) {
            System.out.println("\nInputted number is even");
        } else {
            System.out.println("\nInputted number is odd");
        }

        input.close();
    }
    
}
