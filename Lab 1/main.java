package Labprogramsbankaccount03;
class bankAcct{
    private String accountHolder;
    private double balance;

    bankAcct(String name,double balance){
        this.accountHolder=name;

        if (balance >=0){
            this.balance=balance;

        }else{
            this.balance=0;
        }

    }



    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        if (balance >= 0){
            this.balance = balance;

        }else{
            System.out.println("balance cannot be negative");
        }

    }
    void display(){
        System.out.println("account holder:" + accountHolder);
        System.out.println("balance:" + balance);
    }
}

public class BankAccountExample {
    public static void main(String[] args) {
        bankAcct b=new bankAcct("aasd",1000);

        b.setBalance(3000);
        System.out.println("Test 1:" +b.getBalance());

        b.setBalance(-2000);
        System.out.println("Test 2:" + b.getBalance());

        b.setBalance(0);
        System.out.println("Test 3:" + b.getBalance());

        b.display();



    }
}