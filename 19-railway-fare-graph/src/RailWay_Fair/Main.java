package RailWay_Fair;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Functions fObj = new Functions(50);

        while (true) {
            System.out.println("RAILWAY FARE SYSTEM:");
            System.out.println("1. Add New Station");
            System.out.println("2. Add Fare b/w Two Stations");
            System.out.println("3. Display Fare b/w Two Stations");
            System.out.println("4. Display All Fares from a Station");
            System.out.println("0. Exit");
            System.out.print("Choice:");
            int ch = sc.nextInt();
            sc.nextLine();
            if (ch == 0) {
                System.out.println("Exit:");
                break;
            }
            switch (ch) {
                case 1:
                    System.out.print("Enter Station Name:");
                    fObj.addSt(sc.nextLine());
                    break;
                case 2:
                    System.out.print("Enter First Station:");
                    String s1 = sc.nextLine();
                    System.out.print("Enter Second Station:");
                    String s2 = sc.nextLine();
                    System.out.print("Enter Fare Amount:");
                    int fr = sc.nextInt();
                    fObj.addFr(s1, s2, fr);
                    break;
                case 3:
                    System.out.print("Enter Source Station:");
                    String src = sc.nextLine();
                    System.out.print("Enter Destination Station:");
                    String dest = sc.nextLine();
                    fObj.dispFr(src, dest);
                    break;
                case 4:
                    System.out.print("Enter Station Name:");
                    fObj.dispAllFr(sc.nextLine());
                    break;
                default:
                    System.out.println("Invalid Choice:");
            }
        }
    }
}
