package browsernavigation;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BrowserNavigation browser = new BrowserNavigation(5);

        while (true) {
            System.out.println("\n--- BROWSER MENU ---");
            System.out.println("1. Visit Webpage");
            System.out.println("2. Go Backward");
            System.out.println("3. Go Forward");
            System.out.println("4. View Current Page");
            System.out.println("0. Exit Browser");
            System.out.print("Choose option: ");

            int choice = InputUtil.readInt(sc);

            if (choice == 0) {
                System.out.println("Browser Closed:");
                break;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter Website URL ");
                    String url = InputUtil.readText(sc);
                    browser.visitPage(url);
                    break;
                case 2:
                    browser.goBack();
                    break;
                case 3:
                    browser.goForward();
                    break;
                case 4:
                    browser.viewCurrentPage();
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
