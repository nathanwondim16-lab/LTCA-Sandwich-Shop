import java.util.Scanner;

public class SandwichShop {


    public static void main(String[] args) {
        final double regularPrice = 5.45;
        final double largePrice = 8.95;

        //Creating Scanner object to get user input
        Scanner scanner = new Scanner(System.in);

        // Prompting the user for the size of the sandwich
        System.out.println("What size sandwich do you want?");
        System.out.print("Regular or Large? ");
        String sandwichSize = scanner.next();

        System.out.println(); // Adding an extra line for spacing

        // Prompting the user for their age
        System.out.print("How old are you? ");
        int age = scanner.nextInt();
        scanner.nextLine();

        // Checking user's age to determine discount
        double discount = (age >= 18 && age < 65) ? .10 : (age >= 65) ? .20 : 0;

        double total; // Creating total variable

        // Calculating total based on the sandwich size requested and discount
        if(sandwichSize.equalsIgnoreCase("regular")) {
            total = regularPrice - (regularPrice * discount);
            System.out.printf("\nYour total is: $%.2f", total);

        } else if (sandwichSize.equalsIgnoreCase("large")) {
            total = largePrice - (largePrice * discount);
            System.out.printf("\nYour total is: $%.2f", total);
        }
    }
}

