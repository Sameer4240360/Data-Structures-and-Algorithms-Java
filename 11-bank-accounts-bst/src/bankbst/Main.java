package bankbst;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Functions fObj = new Functions();

        while (true) {
            System.out.println("\nBANKING OPERATIONS:");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. View Balance");
            System.out.println("5. Transfer Amount");
            System.out.println("6. View Transaction History");
            System.out.println("7. View Total Deposit / Withdraw");
            System.out.println("8. View Min/Max Balance");
            System.out.println("0. Exit");
            System.out.print("Choice: ");

            int ch = InputUtil.readInt(sc);
            if (ch == 0) break;
            switch (ch) {
                case 1:
                    System.out.print("A/c No:"); int id = InputUtil.readInt(sc);
                    System.out.print("Title:"); String t = InputUtil.readText(sc);
                    System.out.print("Initial Bal:"); double b = InputUtil.readDouble(sc);
                    fObj.addAc(id, t, b);
                    break;
                case 2:
                    System.out.print("A/c No:"); int dId = InputUtil.readInt(sc);
                    System.out.print("Amount:"); double dAmt = InputUtil.readDouble(sc);
                    fObj.dep(dId, dAmt);
                    break;
                case 3:
                    System.out.print("A/c No:"); int wId = InputUtil.readInt(sc);
                    System.out.print("Amount:"); double wAmt = InputUtil.readDouble(sc);
                    fObj.drw(wId, wAmt);
                    break;
                case 4:
                    System.out.print("A/c No:");
                    fObj.vBal(InputUtil.readInt(sc));
                    break;
                case 5:
                    System.out.print("From A/c:"); int fId = InputUtil.readInt(sc);
                    System.out.print("To A/c:"); int tId = InputUtil.readInt(sc);
                    System.out.print("Amount:"); double tAmt = InputUtil.readDouble(sc);
                    fObj.trns(fId, tId, tAmt);
                    break;
                case 6:
                    System.out.print("A/c No:");
                    fObj.vHist(InputUtil.readInt(sc));
                    break;
                case 7:
                    fObj.vTot();
                    break;
                case 8:
                    fObj.showMinMax();
                    break;
                default:
                    System.out.println("Invalid Choice:");
            }
        }
    }
}
