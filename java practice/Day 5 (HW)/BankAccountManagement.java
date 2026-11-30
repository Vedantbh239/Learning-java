//Problem statement: Create a BankAccount class with account number, holder name and private balance. Initialize it using a constructor
//  Implement deposit, withdrawal and balance display. Reject non-positive transactions and prevent withdrawal when funds are insufficient.

public class BankAccountManagement {
    public static void main(String[] args) {

        BankAccount obj = new BankAccount("Vedant", 1002040, 500, 200, 1200);

        obj.Deposit();
        obj.withdrawal();
        obj.details();
    }
}

class BankAccount {
    String name;
    int accNo;
    private int balance;
    int Deposit;
    int withdrawal;

    BankAccount(String name, int accNo, int Deposit, int withdrawal, int balance) {
        this.name = name;
        this.accNo = accNo;
        this.Deposit = Deposit;
        this.withdrawal = withdrawal;
        this.balance = balance;
    }

    void details() {
        System.out.println("Name: " + this.name);
        System.out.println("Account Number: " + this.accNo);
        System.out.println("Balance: " + this.balance);
    }

    void Deposit() {
        if (Deposit > 0) {
            balance = balance + Deposit;
            System.out.println("Deposit is: " + this.Deposit);
        } else {
            System.out.println("Invalid Deposit Amount");
        }
    }

    void withdrawal() {
        if (withdrawal > 0 && withdrawal <= balance) {
            balance = balance - withdrawal;
            System.out.println("Withdrawal is: " + this.withdrawal);
        } else if (withdrawal <= 0) {
            System.out.println("Invalid Withdrawal Amount");
        } else {
            System.out.println("Insufficient Balance");
        }
    }
}
