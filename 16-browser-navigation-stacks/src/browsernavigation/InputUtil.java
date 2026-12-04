package browsernavigation;

import java.util.Scanner;

/**
 * Small helper for safe console input. Every method reads a whole line and keeps asking
 * until the user types a valid value, so the program does not crash on bad input.
 */
final class InputUtil {

    private InputUtil() {
    }

    static int readInt(Scanner sc) {
        while (true) {
            String s = sc.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.print("Invalid number, try again: ");
            }
        }
    }

    static double readDouble(Scanner sc) {
        while (true) {
            String s = sc.nextLine().trim();
            try {
                return Double.parseDouble(s);
            } catch (NumberFormatException e) {
                System.out.print("Invalid number, try again: ");
            }
        }
    }

    /** Reads a non-empty line of text. */
    static String readText(Scanner sc) {
        while (true) {
            String s = sc.nextLine().trim();
            if (!s.isEmpty()) return s;
            System.out.print("This cannot be empty, try again: ");
        }
    }

    /** Reads true/false (also accepts yes/no, y/n, 1/0). */
    static boolean readBoolean(Scanner sc) {
        while (true) {
            String s = sc.nextLine().trim().toLowerCase();
            if (s.equals("true") || s.equals("yes") || s.equals("y") || s.equals("1")) return true;
            if (s.equals("false") || s.equals("no") || s.equals("n") || s.equals("0")) return false;
            System.out.print("Please type true or false: ");
        }
    }
}
