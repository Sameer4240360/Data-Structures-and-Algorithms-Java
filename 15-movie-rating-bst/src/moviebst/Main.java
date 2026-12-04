package moviebst;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Functions tree = new Functions();
        while (true) {
            System.out.println("\nMOVIE RATING SYSTEM:");
            System.out.println("1.Add Movie");
            System.out.println("2.Search Movie by Rating");
            System.out.println("3.Display Ascending:");
            System.out.println("4.Display Descending:");
            System.out.println("5.Find Highest Rated Movie");
            System.out.println("6.Find Lowest Rated Movie");
            System.out.println("0.Exit");
            System.out.print("Choice:");
            int ch = InputUtil.readInt(sc);
            if (ch == 0) {
                System.out.println("Exit:");
                break;
            }
            switch (ch) {
                case 1:
                    System.out.print("Title:"); String t = InputUtil.readText(sc);
                    System.out.print("Genre:"); String g = InputUtil.readText(sc);
                    System.out.print("Year:"); int y = InputUtil.readInt(sc);
                    System.out.print("Rating:"); float rtg = (float) InputUtil.readDouble(sc);
                    tree.add(t, rtg, g, y);
                    break;
                case 2:
                    System.out.print("Enter Rating:");
                    tree.search((float) InputUtil.readDouble(sc));
                    break;
                case 3:
                    if (tree.rt == null) {
                        System.out.println("No movies yet:");
                        break;
                    }
                    System.out.println("Ascending Order:");
                    tree.asc(tree.rt);
                    break;
                case 4:
                    if (tree.rt == null) {
                        System.out.println("No movies yet:");
                        break;
                    }
                    System.out.println("Descending Order:");
                    tree.desc(tree.rt);
                    break;
                case 5:
                    tree.maxRtg();
                    break;
                case 6:
                    tree.minRtg();
                    break;
                default:
                    System.out.println("Invalid:");
            }
        }
    }
}
