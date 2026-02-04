public class Bank {

    public static void main(String[] args) {

        Account savings = new SavingsAccount(101, "Kumar", 5000);
        Account current = new CurrentAccount(102, "Rahul", 2000);

        System.out.println("--- Savings Account ---");
        savings.deposit(2000);
        savings.withdraw(3000);
        ((SavingsAccount) savings).addInterest();
        savings.displayDetails();

        System.out.println("\n--- Current Account ---");
        current.withdraw(6000);
        current.displayDetails();
    }
}
