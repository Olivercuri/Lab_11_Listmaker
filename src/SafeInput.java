import java.util.Scanner;

public class SafeInput {

    private static final Scanner in = new Scanner(System.in);

    // Get a non-empty String from the user
    public static String getNonZeroLenString(String prompt) {

        String input;

        do {
            System.out.print(prompt);
            input = in.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("Input cannot be empty. Try again.");
            }

        } while (input.isEmpty());

        return input;
    }

    // Get a String that matches a regular expression
    public static String getRegExString(String prompt, String regExPattern) {

        String input;

        do {
            System.out.print(prompt);
            input = in.nextLine();

            if (!input.matches(regExPattern)) {
                System.out.println("Invalid input. Please try again.");
            }

        } while (!input.matches(regExPattern));

        return input;
    }

    // Get an integer within a specified range
    public static int getRangedInt(String prompt, int low, int high) {

        int value;
        boolean valid = false;

        do {
            System.out.print(prompt);

            if (in.hasNextInt()) {
                value = in.nextInt();
                in.nextLine();

                if (value >= low && value <= high) {
                    valid = true;
                    return value;
                } else {
                    System.out.println("Please enter a number between "
                            + low + " and " + high + ".");
                }

            } else {
                String trash = in.nextLine();
                System.out.println("Invalid input: " + trash);
            }

        } while (!valid);

        return 0;
    }

    // Get a Yes or No confirmation
    public static boolean getYNConfirm(String prompt) {

        String input;

        do {
            System.out.print(prompt + " (Y/N): ");
            input = in.nextLine().trim();

            if (input.equalsIgnoreCase("Y")) {
                return true;
            } else if (input.equalsIgnoreCase("N")) {
                return false;
            } else {
                System.out.println("Please enter Y or N.");
            }

        } while (true);
    }
}