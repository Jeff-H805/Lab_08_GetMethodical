import java.util.Scanner;
import java.util.regex.Pattern;

public class Reggie {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // SSN: ###-##-####
        String ssn = getRegExString(in, "Enter your SSN", "^\\d{3}-\\d{2}-\\d{4}$");
        System.out.println("SSN accepted: " + ssn);

        // UC M number: M##### or m#####
        String mNumber = getRegExString(in, "Enter your UC M number", "^(M|m)\\d{5}$");
        System.out.println("M number accepted: " + mNumber);

        // Menu choice: O, S, V, Q (case-insensitive)
        String menuChoice = getRegExString(in, "Enter your menu choice (O/S/V/Q)", "^[OoSsVvQq]$");
        System.out.println("Menu choice accepted: " + menuChoice);
    }

    public static String getRegExString(Scanner pipe, String prompt, String regEx) {
        String input = "";
        boolean valid = false;

        do {
            System.out.print(prompt + ": ");
            input = pipe.nextLine();
            if (Pattern.matches(regEx, input)) {
                valid = true;
            } else {
                System.out.println("Invalid input. Please try again.");
            }
        } while (!valid);

        return input;
    }
}
