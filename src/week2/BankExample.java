package week2;

class Bank{
    int amount;

    void  deposit(int a){
        this.amount=a;
    }
    void checkbalance(){
        System.out.println(amount);
    }
    void withdraw(int a){
        if(amount>=a){
            amount-=a;
        }
        else{
            System.out.println("Insufficient Balance");
        }
    }
}

public class BankExample{
    public static void main(String[] args) {

        Bank obj=new Bank();

        obj.deposit(1000);
        obj.withdraw(5000);
        obj.checkbalance();
    }
}