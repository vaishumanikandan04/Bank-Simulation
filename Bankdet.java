import java.util.*;

public class BankSimulation {
    static class Account {
        String holder;
        double balance;
        List<String> history = new ArrayList<>();

        Account(String holder, double balance) {
            this.holder = holder;
            this.balance = balance;
            history.add("Account created with balance: " + balance);
        }

        void deposit(double amt) {
            if (amt > 0) {
                balance += amt;
                history.add("Deposited: " + amt);
                System.out.println("Balance: " + balance);
            }
        }

        void withdraw(double amt) {
            if (amt > 0 && amt <= balance) {
                balance -= amt;
                history.add("Withdrew: " + amt);
                System.out.println("Balance: " + balance);
            } else System.out.println("Invalid amount or insufficient funds.");
        }

        void showBalance() { System.out.println("Balance: " + balance); }
        void showHistory() { history.forEach(System.out::println); }
    }

    static class SavingsAccount extends Account {
        double rate;
        SavingsAccount(String h, double b, double r) { super(h, b); rate = r; }
        void addInterest() {
            double i = balance * rate / 100;
            balance += i;
            history.add("Interest added: " + i);
            System.out.println("Balance: " + balance);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Name: "); String name = sc.nextLine();
        System.out.print("Initial Balance: "); double bal = sc.nextDouble();
        SavingsAccount acc = new SavingsAccount(name, bal, 5);

        while (true) {
            System.out.println("\n1.Deposit  2.Withdraw  3.Balance  4.History  5.Interest  6.Exit");
            switch (sc.nextInt()) {
                case 1 -> { System.out.print("Amount: "); acc.deposit(sc.nextDouble()); }
                case 2 -> { System.out.print("Amount: "); acc.withdraw(sc.nextDouble()); }
                case 3 -> acc.showBalance();
                case 4 -> acc.showHistory();
                case 5 -> acc.addInterest();
                case 6 -> { return; }
                default -> System.out.println("Invalid choice");
            }
        }
    }
}
