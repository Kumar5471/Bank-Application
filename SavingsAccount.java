public class SavingsAccount extends Account {

    private static final double MIN_BALANCE = 1000;
    private double interestRate = 4.0;

    public SavingsAccount(int accNo, String name, double balance) {
        super(accNo, name, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (balance - amount >= MIN_BALANCE) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Minimum balance ₹1000 required");
        }
    }

    public void addInterest() {
        double interest = (balance * interestRate) / 100;
        balance += interest;
    }
}
