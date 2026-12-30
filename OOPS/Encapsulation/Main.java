package OOPS.Encapsulation;
import java.util.*;


class BankAccount{
    private double balance;

    public BankAccount(double initialBalance){
        if(initialBalance>=0){
            this.balance=initialBalance;
        }
    }

    public double getBalance(){     // Getter
        return balance;
    }

    public void deposit(double amount){     // Setter / Method
        if(amount>0){
            this.balance+=amount;
        }else{
            System.out.println("Enter a positive amount");
        }
    }

    public void withdraw(double amount){
        if(amount>0 && amount<=balance){
            balance-=amount;
        }else{
            System.out.println("Insuffiecient Balance");
        }
    }
}



public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        BankAccount acc=new BankAccount(50000);

        acc.deposit(500000);
        acc.withdraw(2000);
        
        System.out.println(acc.getBalance());
    }
}
