package Task;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Functions fObj = new Functions(100);

        while (true) {
            System.out.println("STUDENT SYSTEM:");
            System.out.println("1. Add New Student");
            System.out.println("2. Search Student by Name");
            System.out.println("0. Exit");
            System.out.print("Choice: ");
            int ch = sc.nextInt();
            sc.nextLine();
            if (ch == 0) {
                System.out.println("Exit:");
                break;
            }
            switch (ch) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String n = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int a = sc.nextInt();
                    fObj.addS(id, n, a);
                    break;
                case 2:
                    System.out.print("Enter Name to Search:");
                    fObj.srch(sc.nextLine());
                    break;
            }
        }
    }
}
