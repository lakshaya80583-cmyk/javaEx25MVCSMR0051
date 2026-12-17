package labprogram.BankAccount03;

class BankAccount {
    private double balance;

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("negative balance not allowed");
        }

    }
}


public class BankAccountEx {
    public static void main(String[] args) {
        BankAccount b1 = new BankAccount();
        //
        //setting void balance
        b1.setBalance(5000);
        System.out.println("Balance:" + b1.getBalance());
        //try to set negative balance
        b1.setBalance(-2000);
        //balance remains unchanged
        System.out.println("Balance:" + b1.getBalance());
    }
}
