public class SavingsAccount {

    private static double rate;
    private double savingBalance;

    public void setSavingsBalance(double d) {
        this.savingBalance = d;
    }

    public double getSavingsBalance() {
        return this.savingBalance;
    }

   public static void setAnnualInterestRate(double r) {
        if (r > 0) {
            rate = r/100;
        } else {
            throw new IllegalArgumentException("Interest rate must be positive");
        }
    }

    public void calculateMonthlyInterest() {
        double monthly = (savingBalance * rate) / 12;
        this.savingBalance += monthly;
    }


    public static void main(String[] args) {

        SavingsAccount saver1 = new SavingsAccount();
        SavingsAccount saver2 = new SavingsAccount();

        saver1.setSavingsBalance(2000.00);
        saver2.setSavingsBalance(3000.00);

        SavingsAccount.setAnnualInterestRate(4);

        saver1.calculateMonthlyInterest();
        saver2.calculateMonthlyInterest();

        System.out.printf("Saver1 balance: %.2f%n",saver1.getSavingsBalance());
        System.out.printf("Saver2 balance: %.2f%n",saver2.getSavingsBalance());
        SavingsAccount.setAnnualInterestRate(5);
        saver1.calculateMonthlyInterest();
        saver2.calculateMonthlyInterest();

        System.out.printf("Saver1 balance: %.2f%n",saver1.getSavingsBalance());
        System.out.printf("Saver2 balance: %.2f%n",saver2.getSavingsBalance());
    }
}
