package week09;

/** A checked exception makes the caller handle an unsuccessful withdrawal. */
public class BankingDemo {
    static class NotEnoughFundsException extends Exception {
        private final double shortfall;
        NotEnoughFundsException(double shortfall) { super("Balance is too low for this withdrawal"); this.shortfall = shortfall; }
        double shortfall() { return shortfall; }
    }

    static class Wallet {
        private double balance;
        Wallet(double openingBalance) { if (openingBalance < 0) throw new IllegalArgumentException("Balance cannot be negative"); balance = openingBalance; }
        double balance() { return balance; }
        void withdraw(double amount) throws NotEnoughFundsException {
            if (amount <= 0) throw new IllegalArgumentException("Withdrawal must be positive");
            if (amount > balance) throw new NotEnoughFundsException(amount - balance);
            balance -= amount;
        }
    }

    public static void main(String[] args) {
        Wallet wallet = new Wallet(3200);
        try { wallet.withdraw(4000); }
        catch (NotEnoughFundsException error) {
            System.out.println(error.getMessage() + "; short by KSh " + error.shortfall());
        }
        System.out.println("Balance unchanged: KSh " + wallet.balance());
    }
}
