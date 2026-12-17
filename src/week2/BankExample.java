package week2;
class Bank{
    int amount;
    void deposit(int a){
        this.amount=a;
    }
    void checkbalance(){
        System.out.println("amount");

    }
}

public class BankExample {
    static void main(String[] args) {
        Bank obj=new Bank();
        obj.deposit(1000);
        obj.checkbalance();
    }
}
