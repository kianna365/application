package gradingsystem;

import java.util.Scanner;

public class numberchecker2 {
    
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        if (number > 0) {
            System.out.println("\n" + number + " is a positive number");
        } else if (number < 0) {
            System.out.println("\n" + number + " is a negative number");
        } else {
            System.out.println("\nInputted number Zero");
        }

        input.close();
    }
}
