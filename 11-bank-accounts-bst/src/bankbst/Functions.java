package bankbst;

/**
 * Bank accounts stored in a binary search tree keyed by account number.
 * Supports deposit, withdraw, transfer, history and bank-wide totals.
 */
class Functions {
    Bank rt;      // root of the tree
    double tD;    // total money deposited in the bank
    double tW;    // total money withdrawn from the bank

    public Functions() {
        rt = null;
        tD = 0;
        tW = 0;
    }

    public void addAc(int id, String t, double b) {
        if (b < 0) {
            System.out.println("Initial balance cannot be negative!");
            return;
        }
        if (fnd(rt, id) != null) {
            System.out.println("ID exists!");
            return;
        }
        rt = addR(rt, id, t, b);
        tD += b;
        System.out.println("Account Created!");
    }

    private Bank addR(Bank n, int id, String t, double b) {
        if (n == null) return new Bank(id, t, b);
        if (id < n.id) n.l = addR(n.l, id, t, b);
        else if (id > n.id) n.r = addR(n.r, id, t, b);
        return n;
    }

    private Bank fnd(Bank n, int id) {
        if (n == null || n.id == id) return n;
        if (id < n.id) return fnd(n.l, id);
        return fnd(n.r, id);
    }

    public void vBal(int id) {
        Bank n = fnd(rt, id);
        if (n != null) System.out.println("Title: " + n.t + " | Balance: " + n.b);
        else System.out.println("Not Found!");
    }

    public void dep(int id, double amt) {
        if (amt <= 0) {
            System.out.println("Amount must be greater than zero!");
            return;
        }
        Bank n = fnd(rt, id);
        if (n != null) {
            n.b += amt;
            n.nD++;
            n.h += "Deposited: +" + amt + "\n";
            tD += amt;
            System.out.println("Deposited! New Bal: " + n.b);
        } else System.out.println("Not Found!");
    }

    public void drw(int id, double amt) {
        if (amt <= 0) {
            System.out.println("Amount must be greater than zero!");
            return;
        }
        Bank n = fnd(rt, id);
        if (n != null) {
            if (n.b >= amt) {
                n.b -= amt;
                n.nW++;
                n.h += "Withdrawn: -" + amt + "\n";
                tW += amt;
                System.out.println("Withdrawn! New Bal: " + n.b);
            } else System.out.println("Insufficient Balance!");
        } else System.out.println("Not Found!");
    }

    public void trns(int fId, int tId, double amt) {
        if (amt <= 0) {
            System.out.println("Amount must be greater than zero!");
            return;
        }
        if (fId == tId) {
            System.out.println("Cannot transfer to the same account:");
            return;
        }
        Bank fN = fnd(rt, fId);
        Bank tN = fnd(rt, tId);
        if (fN != null && tN != null) {
            if (fN.b >= amt) {
                fN.b -= amt;
                fN.nW++;
                fN.h += "Transfer: -" + amt + " to A/c " + tId + "\n";

                tN.b += amt;
                tN.nD++;
                tN.h += "Received: +" + amt + " from A/c " + fId + "\n";
                System.out.println("Transfer Successful:");
            } else System.out.println("Insufficient Balance:");
        } else System.out.println("One or both accounts not found:");
    }

    public void vHist(int id) {
        Bank n = fnd(rt, id);
        if (n != null) {
            System.out.println("\n--- History for A/c " + id + " ---");
            System.out.print(n.h);
            System.out.println("Total No.of Deposits:" + n.nD);
            System.out.println("Total No.of Withdrawals:" + n.nW);
        } else System.out.println("Not Found:");
    }

    public void vTot() {
        System.out.println("Total Deposited in Bank:" + tD);
        System.out.println("Total Withdrawn from Bank:" + tW);
    }

    Bank minN;
    Bank maxN;

    private void findMinMax(Bank n) {
        if (n != null) {
            if (minN == null || n.b < minN.b) minN = n;
            if (maxN == null || n.b > maxN.b) maxN = n;
            findMinMax(n.l);
            findMinMax(n.r);
        }
    }

    public void showMinMax() {
        minN = null; maxN = null;
        findMinMax(rt);
        if (minN == null) {
            System.out.println("No accounts yet:");
            return;
        }
        System.out.println("Min Balance: A/c " + minN.id + "," + minN.b);
        System.out.println("Max Balance: A/c " + maxN.id + "," + maxN.b);
    }
}
