package bankbst;

/** One bank account (node of the binary search tree, ordered by account number). */
class Bank {
    int id;          // account number
    String t;        // account title (holder name)
    double b;        // balance
    String h;        // transaction history text
    int nD;          // number of deposits
    int nW;          // number of withdrawals
    Bank l;          // left child
    Bank r;          // right child

    public Bank(int id, String t, double b) {
        this.id = id;
        this.t = t;
        this.b = b;
        this.h = "Account Created. Bal: " + b + "\n";
        this.nD = 0;
        this.nW = 0;
        this.l = null;
        this.r = null;
    }
}
