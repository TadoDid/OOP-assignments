// Testing class
public class AccountTest {
    public static void main(String[] args) {
        Account acc = new Account("John Doe", 5000);
        System.out.println("Initial balance: " + acc.getBalance());

        acc.deposit(2000); // Valid deposit
        acc.deposit(-100); // Invalid deposit

        acc.withdraw(3000); // Valid withdrawal
        acc.withdraw(10000); // Exceeds balance
        acc.withdraw(-500); // Invalid withdrawal

        System.out.println("Final balance: " + acc.getBalance());
    }
}

