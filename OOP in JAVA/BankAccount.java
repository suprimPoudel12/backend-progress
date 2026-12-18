// package OOP in JAVA;

public class BankAccount {
    private double balance;

    public BankAccount(double initialBalance) {
        if (initialBalance >= 0) {
            this.balance = initialBalance;
        }
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit " + amount + "successfull");
        } else {
            System.out.println("Cant deposit this amount!");
        }
    }

    public void withdraw(double amount) {
        if (amount <= balance && amount > 0) {
            balance -= amount;
            System.out.println("Withdraw $" + amount + "successfull");
        } else {
            System.out.println("Unable to withdraw this amount");
        }
    }

    public double getBalance() {
        return balance;

    }

    public static void main(String[] args) {
        BankAccount acc = new BankAccount(100.0);

        System.out.println("Initial Balance : $" + acc.getBalance());
        acc.deposit(200.0);
        acc.withdraw(28.44);
        acc.deposit(99.99);
        acc.withdraw(22.22);

        System.out.println("Final balance is : $" + acc.getBalance());

        // new BankAccount();
    }

    // getBalance();

}
