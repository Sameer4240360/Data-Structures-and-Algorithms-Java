package colorstack;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ColorStack stack = new ColorStack();

        while (true) {
            System.out.println("\n1.Add Color:");
            System.out.println("2. Remove Color:");
            System.out.println("3. Display Stack:");
            System.out.println("4. Exit:");
            System.out.print("Enter choice:");

            int choice = InputUtil.readInt(scanner);

            switch (choice) {
                case 1:
                    System.out.print("Enter Color Name:");
                    String input = InputUtil.readText(scanner);
                    stack.push(input);
                    break;
                case 2:
                    stack.pop();
                    break;
                case 3:
                    stack.display();
                    break;
                case 4:
                    System.out.println("Exiting:");
                    return;
                default:
                    System.out.println("Invalid Option:");
            }
        }
    }
}
