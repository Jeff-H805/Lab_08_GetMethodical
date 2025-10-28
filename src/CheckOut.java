import java.util.Scanner;

public class CheckOut {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double total = 0.0;
        boolean moreItems;

        do {
            double price = getRangedDouble(in, "Enter the price of your item", 0.50, 10.00);
            total += price;
            moreItems = getYNConfirm(in, "Do you have more items?");
        } while (moreItems);

        System.out.printf("Your total is: $%.2f\n", total);
    }

    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high) {
        double retVal = 0.0;
        String trash = "";
        boolean done = false;

        do {
            System.out.print(prompt + " [$" + low + " - $" + high + "] : ");
            if (pipe.hasNextDouble()) {
                retVal = pipe.nextDouble();
                pipe.nextLine(); // clear the newline
                if (retVal >= low && retVal <= high) {
                    done = true;
                } else {
                    System.out.println("Your input is out of range. Please try again.");
                }
            } else {
                trash = pipe.nextLine();
                System.out.println("Illegal number: " + trash + ". Please enter a valid price.");
            }
        } while (!done);

        return retVal;
    }

    public static boolean getYNConfirm(Scanner pipe, String prompt) {
        String response = "";
        boolean valid = false;
        boolean result = false;

        do {
            System.out.print(prompt + " [Y/N]: ");
            response = pipe.nextLine().trim().toUpperCase();
            if (response.equals("Y")) {
                result = true;
                valid = true;
            } else if (response.equals("N")) {
                result = false;
                valid = true;
            } else {
                System.out.println("Invalid response. Please enter Y or N.");
            }
        } while (!valid);

        return result;
    }
}
