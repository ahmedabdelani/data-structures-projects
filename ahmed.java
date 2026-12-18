import java.util.Scanner;
import java.util.ArrayList;

public class ahmed {
    public static void main(String[] args) {
        BankSystem system = new BankSystem();
        system.runProject();
    }
}

class BankSystem {
    private ArrayList<BankAccount> allAccounts = new ArrayList<>();
    private Scanner ahmed = new Scanner(System.in);

    public void runProject() {
        while (true) {
            System.out.println("\n===== UNIVERSITY BANK PROJECT (OOP) =====");
            System.out.println("1) ADD New Record (Create Account)");
            System.out.println("2) Retrieve Information (Search & Transact)");
            System.out.println("3) Modify a Record (Change Name/Pass)");
            System.out.println("4) Delete a Record (Close Account)");
            System.out.println("5) Exit Program");
            System.out.print(" -> Choice: ");

            int choice = ahmed.nextInt();
            switch (choice) {
                case 1 -> addAccount();
                case 2 -> retrieveInfo();
                case 3 -> modifyAccount();
                case 4 -> deleteAccount();
                case 5 -> System.exit(0);
                default -> System.out.println("Invalid Choice!");
            }
        }
    }

    // 1. إضافة سجل جديد (كما في السبورة)
    private void addAccount() {
        System.out.println("\n--- [ Adding New Student Account ] ---");
        System.out.print("Enter Name: ");
        String name = ahmed.next();
        System.out.print("Set Password: ");
        int p1 = ahmed.nextInt();
        System.out.print("Confirm Password: ");
        int p2 = ahmed.nextInt();

        if (p1 == p2) {
            BankAccount b = new BankAccount(name, p1);
            allAccounts.add(b);
            System.out.println("Record Added! ID: " + b.getId());
        } else {
            System.out.println("Error: Password mismatch.");
        }
    }

    // 2. استرجاع المعلومات (Retrieve)
    private void retrieveInfo() {
        System.out.println("\nRetrieve by: a) Name  b) ID");
        String sub = ahmed.next();
        BankAccount found = (sub.equalsIgnoreCase("a")) ? searchByName() : searchById();

        if (found != null) {
            found.performTransactions(false); // يدخل يعمل عمليات سحب وإيداع
        } else {
            System.out.println("Record not found.");
        }
    }

    // 3. تعديل سجل (Modify)
    private void modifyAccount() {
        System.out.print("Enter ID to modify: ");
        BankAccount found = searchById();
        if (found != null) {
            System.out.print("Enter password to confirm: ");
            if (ahmed.nextInt() == found.getPassword()) {
                System.out.println("What to modify? 1) Name 2) Password");
                int c = ahmed.nextInt();
                if (c == 1) {
                    System.out.print("New Name: ");
                    found.setName(ahmed.next());
                } else {
                    System.out.print("New Password: ");
                    found.setPassword(ahmed.nextInt());
                }
                System.out.println("Record Updated!");
                
            }
        }
    }

    // 4. حذف سجل (Delete)
    private void deleteAccount() {
        System.out.print("Enter ID to delete: ");
        BankAccount found = searchById();
        if (found != null) {
            System.out.print("Confirm password to DELETE: ");
            if (ahmed.nextInt() == found.getPassword()) {
                allAccounts.remove(found);
                System.out.println("Account Closed Successfully.");
            }
        }
    }

    // دوال مساعدة للبحث
    private BankAccount searchByName() {
        System.out.print("Name: ");
        String n = ahmed.next();
        for (BankAccount a : allAccounts) if (a.getName().equalsIgnoreCase(n)) return a;
        return null;
    }

    private BankAccount searchById() {
        System.out.print("ID: ");
        int id = ahmed.nextInt();
        for (BankAccount a : allAccounts) if (a.getId() == id) return a;
        return null;
    }
}

// كلاس الحساب (نفس اللي عملناه بس هنضيف الجيتر للباسورد)
class BankAccount {
    private String name;
    private static int idGen = 1000;
    private int id;
    private double balance;
    private int password;
    private Scanner ahmed = new Scanner(System.in);

    public BankAccount(String name, int pass) {
        this.id = ++idGen;
        this.name = name;
        this.password = pass;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getPassword() { return password; }
    public void setName(String name) { this.name = name; }
    public void setPassword(int password) { this.password = password; }

    public void performTransactions(boolean skip) {
        // نفس ميثود العمليات السابقة (سحب، إيداع، استعلام)
        System.out.println("Welcome " + name + "! (Balance: " + balance + ")");
        // ... (كود السحب والإيداع هنا)
    }
}