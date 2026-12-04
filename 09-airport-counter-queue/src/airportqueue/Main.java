package airportqueue;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Functions q = new Functions();

        while (true) {
            System.out.println("========== AIRPORT COUNTER ==========");
            System.out.println("1. Add Passenger:");
            System.out.println("2. Process All Passengers");
            System.out.println("0. Exit System");
            System.out.print("Choice: ");

            int choice = InputUtil.readInt(sc);

            if (choice == 0) {
                System.out.println("Program Close:");
                break;
            }
            switch (choice) {
                case 1:
                    System.out.print("Passenger Name:");
                    String name = InputUtil.readText(sc);

                    System.out.print("Passport Number:");
                    String pass = InputUtil.readText(sc);

                    q.enq(name, pass);
                    System.out.println();
                    break;

                case 2:
                    q.processAll();
                    break;

                default:
                    System.out.println("Invalid Option:");
            }
        }
    }
}
