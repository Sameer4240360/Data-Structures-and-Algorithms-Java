package Tree_Structure;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Function f = new Function();
        Scanner sc = f.s;
        while (true) {
            System.out.println("STUDENT CGPA:");
            System.out.println("1. Store CGPA");
            System.out.println("2. Search CGPA");
            System.out.println("3. Find Maximum CGPA");
            System.out.println("4. Find Minimum CGPA");
            System.out.println("0. Exit");
            System.out.print("Choice: ");
            int ch = sc.nextInt();
            if (ch == 0) {
                System.out.println("Exit:");
                break;
            }
            switch (ch) {
                case 1: f.insert(); break;
                case 2: f.search(); break;
                case 3: f.findMax(); break;
                case 4: f.findMin(); break;
                default: System.out.println("Invalid choice:");
            }
        }
    }
}
