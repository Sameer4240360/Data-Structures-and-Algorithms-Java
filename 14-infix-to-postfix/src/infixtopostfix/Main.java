package infixtopostfix;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Functions obj = new Functions();

        System.out.println("--- Infix to Postfix Converter ---");
        System.out.println("(Type 'exit' to quit)");

        while (true) {
            System.out.print("\nEnter Infix Expression (A+B*C):");
            String infix = sc.nextLine();

            if (infix.trim().equalsIgnoreCase("exit")) {
                System.out.println("Program Closed:");
                break;
            }

            infix = infix.replaceAll(" ", "");

            String error = obj.validate(infix);
            if (error != null) {
                System.out.println("Error: " + error);
                continue;
            }

            String postfix = obj.infixtpostFix(infix);

            System.out.println("Original Infix:" + infix);
            System.out.println("Converted Postfix:" + postfix);
        }
    }
}
