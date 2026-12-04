package studentarray;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Functions manager = new Functions();

        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Add Student (End)");
            System.out.println("2. Display All Students");
            System.out.println("3. Display First Student");
            System.out.println("4. Add Student at Front");
            System.out.println("5. Add Student at Index");
            System.out.println("6. Delete at End");
            System.out.println("7. Delete at Front");
            System.out.println("8. Display Last Student");
            System.out.println("0. Exit");
            System.out.print("Choose Option: ");

            int choice = InputUtil.readInt(sc);

            if (choice == 0) break;

            int id, age;
            String name;
            double cgpa;
            int index;

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: "); id = InputUtil.readInt(sc);
                    System.out.print("Enter Name: "); name = InputUtil.readText(sc);
                    System.out.print("Enter Age: "); age = InputUtil.readInt(sc);
                    System.out.print("Enter CGPA: "); cgpa = InputUtil.readDouble(sc);
                    manager.addStudent(id, name, age, cgpa);
                    break;

                case 2:
                    manager.displayAll();
                    break;

                case 3:
                    manager.displayFirst();
                    break;

                case 4:
                    System.out.print("Enter ID: "); id = InputUtil.readInt(sc);
                    System.out.print("Enter Name: "); name = InputUtil.readText(sc);
                    System.out.print("Enter Age: "); age = InputUtil.readInt(sc);
                    System.out.print("Enter CGPA: "); cgpa = InputUtil.readDouble(sc);
                    manager.addAtFront(id, name, age, cgpa);
                    break;

                case 5:
                    System.out.print("Enter Index: "); index = InputUtil.readInt(sc);
                    System.out.print("Enter ID: "); id = InputUtil.readInt(sc);
                    System.out.print("Enter Name: "); name = InputUtil.readText(sc);
                    System.out.print("Enter Age: "); age = InputUtil.readInt(sc);
                    System.out.print("Enter CGPA: "); cgpa = InputUtil.readDouble(sc);
                    manager.addAtIndex(index, id, name, age, cgpa);
                    break;

                case 6:
                    manager.deleteAtEnd();
                    break;

                case 7:
                    manager.deleteAtFront();
                    break;
                case 8:
                    manager.displayLast();
                    break;

                default:
                    System.out.println("Invalid choice:");
            }
        }
        System.out.println("Program Closed:");
    }
}
