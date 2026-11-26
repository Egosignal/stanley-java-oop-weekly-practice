package week08;

/** Processes different payment types through a shared abstract contract. */
public class PaymentMethodsDemo {
    abstract static class PaymentMethod {
        private final String payer;
        PaymentMethod(String payer) { this.payer = payer; }
        String payer() { return payer; }
        abstract String description();
        void process(double amount) {
            if (!Double.isFinite(amount) || amount <= 0) throw new IllegalArgumentException("Amount must be positive");
            System.out.printf("%s paid KSh %.2f using %s%n", payer, amount, description());
        }
    }
    static class MobileMoney extends PaymentMethod {
        private final String phone;
        MobileMoney(String payer, String phone) { super(payer); this.phone = phone; }
        @Override String description() { return "mobile money to " + phone; }
    }
    static class BankCard extends PaymentMethod {
        private final String lastFour;
        BankCard(String payer, String cardNumber) {
            super(payer);
            if (cardNumber == null || cardNumber.length() < 4) throw new IllegalArgumentException("Card number needs at least four digits");
            lastFour = cardNumber.substring(cardNumber.length() - 4);
        }
        @Override String description() { return "card ending " + lastFour; }
    }
    public static void main(String[] args) {
        PaymentMethod[] payments = {new MobileMoney("Nia", "07xx xxx 321"), new BankCard("Tariq", "1234567812345678")};
        for (PaymentMethod payment : payments) payment.process(1250);
    }
}
