package bankaccounts;

/** One bank account. */
class Bank {
    String accountNumber;
    String name;           // account holder
    double balance;
    String accountType;    // Savings or Current

    public Bank(String accountNumber, String name, double initialDeposit, String a) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.balance = initialDeposit;
        this.accountType = a;
    }
}
