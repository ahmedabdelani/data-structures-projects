
/*
import java.util.Scanner;
public class array {
  static Scanner ahmed = new Scanner(System.in);

    public static void main(String[] args) {


             System.out.println("*****employee******* ");

employee e1 = new employee ();
employee e2 = new employee ();

             System.out.println("*****manegr******* ");

manger m1 =new manger();
manger m2 =new manger();
             System.out.println("*****employee******* ");
e1.disblay();
e2.disblay();
             System.out.println("*****manegr******* ");
m1.disblay();
m2.disblay();


    }
    public static class employee
    {
        private String name ;
        
        private int salary ;

        public employee ( )
        {
             System.out.print("Enter the name : ");
             name=ahmed.next();
            
             System.out.print("Enter the salary : ");
             salary=ahmed.nextInt();

        }
        public void set_name(String n)
        {
            name = n;
        }
        public String get_name()
        {
            return name ;
        }
        public void set_salary(int s)
        {
            salary= s;
        }
        public int get_salary()
        {
            return salary;
        }

        public void disblay()
        {           
              System.out.println(" name is : " +name);
             System.out.println(" salary = " + salary);
        }
      
    }
    static class manger extends employee 
    {
        private int bonus ;

        public manger()
        {
             System.out.print(" Enter the bonus ");
             bonus = ahmed.nextInt();
        }
        public void set_bonu(int b)
        {
            bonus=b;
        }
        public int get_bonus ()
        {
            return bonus;
        }
        public int get_full_salary_and_bonus()
        {
            return (get_salary()+get_bonus());
        }
        public void disblay ()
        {
                  
             System.out.println(" name is : " + get_name());
             System.out.println(" salary after add bonus = " + get_salary());
             System.out.println(" salary before add bonus = " + get_full_salary_and_bonus());
       }

    }
    
    }
*/

import java.util.ArrayList;
import java.util.Scanner;

// الكلاس الأساسي لتشغيل البرنامج
public class SimplifiedBankingSystem {
    public static void main(String[] args) {
       
             System.out.println(" name is : " );
        

    }
}




/*  
// 1. التجريد (Abstraction)
abstract class BankAccount {
    private static int idCounter = 1000;
    private int accountId;
    private String accountName;
    protected double balance;

    public BankAccount(String accountName, double initialBalance) {
        this.accountId = ++idCounter;
        this.accountName = accountName;
        this.balance = initialBalance;
    }

    public int getAccountId() { return accountId; }
    public String getAccountName() { return accountName; }
    public double getBalance() { return balance; }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit Successful. New Balance: " + balance);
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdraw Successful. New Balance: " + balance);
        } else {
            System.out.println("Insufficient Balance!");
        }
    }

    public abstract void displayAccountInfo();
}

// 2. الوراثة (Inheritance)
class SavingsAccount extends BankAccount {
    public SavingsAccount(String name, double balance) { super(name, balance); }
    @Override
    public void displayAccountInfo() {
        System.out.printf("[Savings] ID: %d | Name: %s | Balance: %.2f\n", getAccountId(), getAccountName(), getBalance());
    }
}

class CurrentAccount extends BankAccount {
    public CurrentAccount(String name, double balance) { super(name, balance); }
    @Override
    public void displayAccountInfo() {
        System.out.printf("[Current] ID: %d | Name: %s | Balance: %.2f\n", getAccountId(), getAccountName(), getBalance());
    }
}

// 3. إدارة النظام والقوائم (Menu System)
class BankMenu {
    private ArrayList<BankAccount> accounts = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void startSystem() {
        int choice = 0;
        do {
            showMainMenu();
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine(); 
                handleMainChoice(choice);
            } else {
                System.out.println("Invalid Input! Please enter a number.");
                scanner.nextLine();
            }
        } while (choice != 5);
    }

    private void showMainMenu() {
        System.out.println("\n===========================================");
        System.out.println("   BANKING SYSTEM MENU                     ");
        System.out.println("===========================================");
        System.out.println("  1) ADD New Account");
        System.out.println("  2) Retrieve Information");
        System.out.println("  3) Deposit / Withdraw");
        System.out.println("  4) Delete Account");
        System.out.println("  5) Exit Program");
        System.out.print("Choose option: ");
    }

    private void handleMainChoice(int choice) {
        switch (choice) {
            case 1: addAccount(); break;
            case 2: retrieveInfo(); break;
            case 3: modifyAccount(); break;
            case 4: deleteAccount(); break;
            case 5: System.out.println("Goodbye!"); break;
            default: System.out.println("Invalid choice!");
        }
    }

    private void addAccount() {
        System.out.println("1- Savings | 2- Current");
        int type = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Initial Deposit: ");
        double bal = scanner.nextDouble();
        
        if (type == 1) accounts.add(new SavingsAccount(name, bal));
        else accounts.add(new CurrentAccount(name, bal));
        
        System.out.println("Account Created Successfully.");
    }

    private void retrieveInfo() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
            return;
        }
        System.out.println("--- All Accounts ---");
        for (BankAccount a : accounts) {
            a.displayAccountInfo();
        }
    }

    private void modifyAccount() {
        System.out.print("Enter Account ID: ");
        int id = scanner.nextInt();
        for (BankAccount a : accounts) {
            if (a.getAccountId() == id) {
                System.out.println("1- Deposit | 2- Withdraw");
                int op = scanner.nextInt();
                System.out.print("Amount: ");
                double amt = scanner.nextDouble();
                if (op == 1) a.deposit(amt); else a.withdraw(amt);
                return;
            }
        }
        System.out.println("Account not found.");
    }

    private void deleteAccount() {
        System.out.print("Enter Account ID to delete: ");
        int id = scanner.nextInt();
        boolean removed = accounts.removeIf(a -> a.getAccountId() == id);
        if (removed) System.out.println("Account Deleted.");
        else System.out.println("Account not found.");
        
    }
}