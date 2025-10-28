import java.util.Scanner;

/**
 * DevTest class to test input validation methods
 * @author Jeffrey Hernandez herna2jo@mail.uc.edu
 */
public class DevTest
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
/*
        // Test GetNonZeroLenString
        String name = getNonZeroLenString(in, "Enter your name: ");
        System.out.println("Hello, " + name + "!");


       // 2nd test for library
        name = SafeInput.getNonZeroLenString(in, "Enter your name: ");
        System.out.println("Hello, " + name + "!");


        double salary = getDouble(in, "Enter your salary: ");
        System.out.printf("Your salary is " + salary);

        double salary = SafeInput.getDouble(in, "Enter your salary: ");
        System.out.printf("Your salary is " + salary);

        double price = getRangedDouble(in, "Enter the price: ", .01, 10.01);
        System.out.println("The price is " + price);
        //2nd test for library
         price = SafeInput.getRangedDouble(in, "Enter the price: ", .01, 10.01);
        System.out.println("The price is " + price);

        boolean confirm = getYNConfirm(in, "Do you want to continue?");
        System.out.println("User response: " + confirm);

        //2nd test for library
        boolean confirm = SafeInput.getYNConfirm(in, "Do you want to continue?");
        System.out.println("User response: " + confirm);
*/
        String email = SafeInput.getRegExString(in, "Enter your email address: ", "^[\\w.]+@[\\w.]+$");
        System.out.println("Your email address is: " + email);


    }
    // Method defs go here

    /**
     * Get a non-zero length string from the user
     * @param pipe   Scanner to use for input
     * @param prompt prompt to display to the user to indicate what to enter
     * @return A non-empty String
     */
    public static String getNonZeroLenString(Scanner pipe, String prompt)
    {

        String retString = "";

        do {
            System.out.print(prompt);
            retString = pipe.nextLine();
            if (retString.isEmpty())
            {
                System.out.println("You must enter at least one character. Please try again.");
            }

        } while (retString.isEmpty());

        return retString;
    }

    /**
     * Get an integer from the user
     * @param pipe Scanner to use for input
     * @param prompt prompt to display to the user to indicate what to enter
     * @return any integer
     */
    public static int getInt(Scanner pipe, String prompt)
    {
        int retInt = 0;
        String trash = "";
        boolean done = false;

        do {
            System.out.print(prompt);
            if (pipe.hasNextInt())
            {
                    retInt = pipe.nextInt();
                    pipe.nextLine(); // clear the buffer
                    done = true;
            }
            else // Not a number
            {
                trash = pipe.nextLine();
                System.out.println("Illegal number: " + trash + ". Please enter a valid number.");
            }
        } while (!done);

        return retInt;
    }


    /**
     * Get any double from the user
     * @param pipe Scanner to use for input
     * @param prompt prompt to display to the user to indicate what to enter
     * @return any double
     */
    public static double getDouble(Scanner pipe, String prompt)
    {
        double retVal = 0;
        String trash = "";
        boolean done = false;

        do {
            System.out.print(prompt);
            if (pipe.hasNextDouble())
            {
                retVal = pipe.nextDouble();
                pipe.nextLine(); // clear the buffer
                done = true;
            }
            else // Not a number
            {
                trash = pipe.nextLine();
                System.out.println("Illegal number: " + trash + ". Please enter a valid number.");
            }
        } while (!done);

        return retVal;
    }

/**

     * Get an integer within a specific range from the user
     * @param pipe Scanner to use for input
     * @param prompt prompt to display to the user to indicate what to enter
     * @param low  low end of the range (inclusive)
     * @param high  high end of the range (inclusive)
     * @return an integer within the specified range
     */
    public static int getRangedInt(Scanner pipe, String prompt, int low, int high)
    {
        int retVal = 0;
        String trash = "";
        boolean done = false;

        do {
            System.out.print(prompt + "[" + low + " - " + high + "] : ");
            if (pipe.hasNextInt())
            {
                retVal = pipe.nextInt();
                pipe.nextLine(); // clear the new line from the buffer
                if (retVal < low || retVal > high)
                {
                    System.out.println("Your input is out of range. Please try again.");
                }
                else
                {
                    done = true;
                }
            }
            else // Not a number
            {
                trash = pipe.nextLine();
                System.out.println("Illegal number: " + trash + ". Please enter a valid number.");
            }
        } while (!done);

        return retVal;
    }


    /**

     * Get an double within a specific range from the user
     * @param pipe Scanner to use for input
     * @param prompt prompt to display to the user to indicate what to enter
     * @param low  low end of the range (inclusive)
     * @param high  high end of the range (inclusive)
     * @return an integer within the specified range
     */
    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high)
    {
        double retVal = 0;
        String trash = "";
        boolean done = false;

        do {
            System.out.print(prompt + "[" + low + " - " + high + "] : ");
            if (pipe.hasNextDouble())
            {
                retVal = pipe.nextDouble();
                pipe.nextLine(); // clear the new line from the buffer
                if (retVal < low || retVal > high)
                {
                    System.out.println("Your input is out of range. Please try again.");
                }
                else
                {
                    done = true;
                }
            }
            else // Not a number
            {
                trash = pipe.nextLine();
                System.out.println("Illegal number: " + trash + ". Please enter a valid number.");
            }
        } while (!done);

        return retVal;
    }

    /**
     * Get a yes/no confirmation from the user
     * @param pipe Scanner to use for input
     * @param prompt prompt to display to the user to indicate what to enter
     * @return true for Y, false for N
     */
    public static boolean getYNConfirm(Scanner pipe, String prompt)
    {
        String response = "";
        boolean retVal = false;
        boolean done = false;

        do {
            System.out.print(prompt + " [Y/N]: ");
            response = pipe.nextLine().toUpperCase();
            if (response.equals("Y"))
            {
                retVal = true;
                done = true;
            }
            else if (response.equals("N"))
            {
                retVal = false;
                done = true;
            }
            else
            {
                System.out.println("You must enter Y or N. Please try again.");
            }
        } while (!done);

        return retVal;
    }
/**

     * Get a string that matches a regular expression
     * @param pipe Scanner to use for input
     * @param prompt prompt to display to the user to indicate what to enter and the Regex
     * @param regEx regular expression the input must match
     * @return A string that matches the provided regular expression
     */
    public static String getRegExString(Scanner pipe, String prompt, String regEx)
    {
        String retString = "";
        boolean done = false;

        do {
            System.out.print(prompt + "[" + regEx +"] : ");
            retString = pipe.nextLine();
            if (retString.matches(regEx))
            {
                done = true;
            }
            else
            {
                System.out.println("Your input does not match the required format: " + regEx + ". Please try again.");
            }

        } while (!done);

        return retString;
    }
}
