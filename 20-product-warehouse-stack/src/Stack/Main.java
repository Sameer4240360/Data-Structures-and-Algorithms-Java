package Stack;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Functions warehouse = new Functions();

        while (true) {
            System.out.println("\n1. Enter Product:");
            System.out.println("2. Move Product:");
            System.out.println("3. Display Warehouse:");
            System.out.println("0. Exit:");
            System.out.print("Select Option:");
            int choice = sc.nextInt();
            if (choice == 0) break;
            switch (choice) {
                case 1:
                    System.out.print("Enter ID:");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Title:");
                    String title = sc.nextLine();
                    System.out.print("Enter Price:");
                    double price = sc.nextDouble();
                    warehouse.push(id, title, price);
                    break;
                case 2:
                    warehouse.pop();
                    break;
                case 3:
                    warehouse.display();
                    break;
                default:
                    System.out.println("Invalid Option:");
            }
        }
        System.out.println("Program Ended:");
    }
}
