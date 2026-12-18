import java.util.Scanner;

public class BankSystem {
    static Scanner input = new Scanner(System.in);
    BankAccount head = null;

    public static void main(String[] args) {
        BankSystem system = new BankSystem();
        system.runProgram();
    }

    public void runProgram() {
        printWelcomeMessage();
        int mainChoice = 0;

        while (mainChoice != 3) {
            // استدعاء دالة طباعة القائمة الرئيسية
            printMainMenu();
            mainChoice = input.nextInt();

            if (mainChoice == 1) {
                head = new BankAccount(head, head); 
                head.runAccountMenu();
            } 
            else if (mainChoice == 2) {
                if (head == null) {
                    System.out.println("Error: No accounts created yet!");
                } else {
                    searchSystem(head);
                }
            } 
            else if (mainChoice == 3) {
                System.out.println("System Shutdown. Goodbye!");
                System.exit(0);
            } else {
                System.out.println("Invalid choice, please try again.");
            }
        }
    }

    // ==========================================
    // دوال واجهة المستخدم (Menus & Messages)
    // ==========================================
    private void printWelcomeMessage() {
        System.out.println("***************************************************");
        System.out.println("* *");
        System.out.println("* WELCOME TO FUTURE EGYPT ISLAMIC BANK (FEIB)     *");
        System.out.println("* *");
        System.out.println("***************************************************");
    }

    private void printMainMenu() {
        System.out.println("\n===============================");
        System.out.println("   BANK SYSTEM - FUTURE EGYPT  ");
        System.out.println("===============================");
        System.out.println("1) Create New Account");
        System.out.println("2) Search and Access Account");
        System.out.println("3) Exit Program");
        System.out.print("-> Choice: ");
    }

    // ==========================================
    // نظام البحث
    // ==========================================
    public void searchSystem(BankAccount current) {
        System.out.println("\n--- Search System ---");
        System.out.println("1) Search by ID");
        System.out.println("2) Search by Name");
        System.out.print("-> Choice: ");
        int searchChoice = input.nextInt();

        BankAccount found = null;

        if (searchChoice == 1) {
            System.out.print("Enter ID: ");
            int searchId = input.nextInt();
            found = findById(current, searchId);
        } else if (searchChoice == 2) {
            System.out.print("Enter Name: ");
            String searchName = input.next();
            found = findByName(current, searchName);
        }

        if (found != null) {
            found.runAccountMenu();
        } else {
            System.out.println("Error: Account not found!");
        }
    }

    public BankAccount findById(BankAccount node, int id) {
        if (node == null) return null;
        if (node.get_id() == id) return node;
        return findById(node.nextAccount, id);
    }

    public BankAccount findByName(BankAccount node, String name) {
        if (node == null) return null;
        if (node.get_name().equalsIgnoreCase(name)) return node;
        return findByName(node.nextAccount, name);
    }

    // ==========================================
    // الكلاس الداخلي الخاص ببيانات الحساب
    // ==========================================
    public static class BankAccount {
        private static int idCounter = 1000;
        
        // حدود العمليات المالية
        private final double MAX_DEPOSIT = 20000.0;
        private final double MAX_WITHDRAW = 10000.0;

        private String name;
        private int id;
        private double balance;
        private int password;
        
        public BankAccount nextAccount; 
        private BankAccount rootHead;

        public BankAccount(BankAccount previous, BankAccount root) {
            this.nextAccount = previous;
            this.rootHead = (root == null) ? this : root;
            this.id = ++idCounter;
            
            System.out.println("\n*** Creating New Account (ID: " + id + ") ***");
            System.out.print("Enter name: ");
            this.name = input.next();
            System.out.print("Create 4-digit password: ");
            this.password = input.nextInt();
            this.balance = 0.0;
            
            System.out.println("Account created successfully!");
        }

        // دالة طباعة قائمة الحساب
        private void printAccountMenu() {
            System.out.println("\n--- Menu for: " + name + " (ID: " + id + ") ---");
            System.out.println("1) Deposit");
            System.out.println("2) Withdrawal");
            System.out.println("3) Balance Inquiry (5 EGP Fee)");
            System.out.println("4) Display Info");
            System.out.println("5) Search Another Account");
            System.out.println("6) Back to Main Menu");
            System.out.println("7) Full Exit");
            System.out.print("-> Choice: ");
        }

        public void runAccountMenu() {
            int choice = 0;
            while (choice != 6) {
                // استدعاء دالة الطباعة الخاصة بالحساب
                printAccountMenu();
                choice = input.nextInt();

                if (choice == 7) System.exit(0);
                if (choice == 6) break;
                
                if (choice == 5) {
                    new BankSystem().searchSystem(this.rootHead); 
                    continue; 
                }
                
                handleTransaction(choice);
            }
        }

        private void handleTransaction(int choice) {
            System.out.print("Enter Password: ");
            if (input.nextInt() != password) {
                System.out.println("Error: Incorrect password!");
                return;
            }

            switch (choice) {
                case 1: // إيداع
                    System.out.print("Enter deposit amount: ");
                    double depositAmt = input.nextDouble();
                    
                    if (depositAmt <= 0) {
                        System.out.println("Error: Invalid amount.");
                    } else if (depositAmt > MAX_DEPOSIT) {
                        System.out.println("Error: Maximum allowed deposit per transaction is " + MAX_DEPOSIT + " EGP.");
                    } else {
                        balance += depositAmt;
                        System.out.println("Success: Deposit accepted. Current balance: " + balance + " EGP.");
                    }
                    break;
                    
                case 2: // سحب
                    System.out.print("Enter withdrawal amount: ");
                    double withdrawAmt = input.nextDouble();
                    
                    if (withdrawAmt <= 0) {
                        System.out.println("Error: Invalid amount.");
                    } else if (withdrawAmt > MAX_WITHDRAW) {
                        System.out.println("Error: Maximum allowed withdrawal per transaction is " + MAX_WITHDRAW + " EGP.");
                    } else if (withdrawAmt > balance) {
                        System.out.println("Error: Insufficient balance!");
                    } else {
                        balance -= withdrawAmt;
                        System.out.println("Success: Withdrawal accepted. Remaining balance: " + balance + " EGP.");
                    }
                    break;
                    
                case 3: // استعلام
                    if (balance >= 5) {
                        balance -= 5;
                        System.out.println("Current Balance: " + balance + " EGP (5 EGP fee deducted).");
                    } else {
                        System.out.println("Error: Insufficient balance to cover the 5 EGP inquiry fee.");
                    }
                    break;
                    
                case 4: // عرض البيانات
                    display();
                    break;
                    
                default:
                    System.out.println("Invalid transaction choice.");
            }
        }

        public void display() {
            System.out.println("\n--- Account Details ---");
            System.out.println("Name    : " + name);
            System.out.println("ID      : " + id);
            System.out.println("Balance : " + balance + " EGP");
            System.out.println("-----------------------");
        }

        public int get_id() { return id; }
        public String get_name() { return name; }
    }
}