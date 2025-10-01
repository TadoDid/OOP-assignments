// Account class extends Bank
class Account extends Bank {

    public Account(String accountName, double balance) {
        super(accountName, balance);
    }

    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            logTransaction("Deposit of " + amount + " to " + accountName + " successful. New balance: " + balance);
        } else {
            logTransaction("Failed deposit attempt of " + amount + " to " + accountName + ". Invalid amount.");
            System.out.println("Deposit amount must be greater than 0");
        }
    }

    @Override
    public void withdraw(double amount) {
        if (amount > balance) {
            logTransaction("Withdrawal of " + amount + " from " + accountName + " failed. Exceeded balance.");
            System.out.println("Withdrawal amount exceeded account balance");
        } else if (amount > 0) {
            balance -= amount;
            logTransaction("Withdrawal of " + amount + " from " + accountName + " successful. New balance: " + balance);
        } else {
            logTransaction("Failed withdrawal attempt of " + amount + " from " + accountName + ". Invalid amount.");
            System.out.println("Withdrawal amount must be greater than 0");
        }
    }

    @Override
    public double getBalance() {
        logTransaction("Balance check for " + accountName + ". Current balance: " + balance);
        return balance;
    }
}

