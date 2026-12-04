package bookbst;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Lib lib = new Lib();
        while (true) {
            System.out.println("\nLIB MENU:");
            System.out.println("1.Add Book");
            System.out.println("2.List by Author");
            System.out.println("3.Count Available");
            System.out.println("4.Find Range");
            System.out.println("5.Display Authors With Books:");
            System.out.println("0.Exit");
            System.out.print("Choice:");
            int ch = InputUtil.readInt(sc);
            if (ch == 0) {
                System.out.print("Exit:");
                break;
            }
            switch (ch) {
                case 1:
                    System.out.print("ID:"); int id = InputUtil.readInt(sc);
                    System.out.print("Title:"); String t = InputUtil.readText(sc);
                    System.out.print("Author:"); String a = InputUtil.readText(sc);
                    System.out.print("Avail (true/false):"); boolean av = InputUtil.readBoolean(sc);
                    lib.add(id, t, a, av);
                    break;
                case 2:
                    System.out.print("Author Name:");
                    String sa = InputUtil.readText(sc);
                    if (lib.listA(lib.rt, sa) == 0) {
                        System.out.println("No books found for this author:");
                    }
                    break;
                case 3:
                    System.out.println("Available:" + lib.cntAv(lib.rt));
                    break;
                case 4:
                    System.out.print("Min ID:"); int mn = InputUtil.readInt(sc);
                    System.out.print("Max ID:"); int mx = InputUtil.readInt(sc);
                    if (mn > mx) {
                        System.out.println("Min ID cannot be greater than Max ID:");
                        break;
                    }
                    if (lib.inRng(lib.rt, mn, mx) == 0) {
                        System.out.println("No books in this range:");
                    }
                    break;
                case 5:
                    if (lib.rt == null) {
                        System.out.println("No books yet:");
                        break;
                    }
                    System.out.println("Authors and Book ID:");
                    lib.displayAuthorsWithBooks(lib.rt);
                    break;
                default:
                    System.out.println("Invalid");
            }
        }
    }
}
