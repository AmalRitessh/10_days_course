abstract class BankAccount{
    
    private String AccountUserName;
    private double Balance;
    
    BankAccount(String AccountUserName, double Balance){
        this.AccountUserName = AccountUserName;
        this.Balance = Balance;
    }
    
    void setAccountUserName(String name){
        this.AccountUserName = name;
    }
    
    void setBalance(double balance){
        this.Balance = balance;
    }
    
    private String getAccountUserName(){
        return this.AccountUserName;
    }
    
    private double getBalance(){
        return this.Balance;
    }
    
    void deposit(double amount){
        if (amount <= 0) System.out.println("Enter approprate amount.");
        else{
            this.Balance += amount;
            System.out.println("Amount " + amount + " added to account\nCurrent balance: " + this.Balance);
        }
    }
    
    void withdraw(double amount){
        if (amount <= 0) System.out.println("Enter approprate amount.");
        else if (this.Balance < amount) System.out.println("Insufficient Balance.");
        else {
            this.Balance -= amount;
            System.out.println("Amount " + amount + " has been withdrawn\nCurrent balance: " + this.Balance);
        }
    }
    
    void display(){
        System.out.println("Bank Account Details:");
        System.out.println("Account UserName: " + getAccountUserName());
        System.out.println("Account Balance: " + getBalance());
    }
    
}

class SavingAccount extends BankAccount{
    SavingAccount(String name, double amount){
        super(name, amount);
    }
}


public class Main{
    public static void main(String[] args){
        SavingAccount u1 = new SavingAccount("Amal", 5000.00);
        u1.deposit(500.00);
        u1.withdraw(10000.00);
        u1.display();
    }
}