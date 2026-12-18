import java.util.Scanner;

public class Person {

    private String name;
    private int age;

    private static int count = 0;

    public Person() {
        count++;
    }

    public Person(String name, int age) {
        this();
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("------------");
    }

    public static int menu(Scanner input) {
        System.out.println("\n===== MENU =====");
        System.out.println("1- Create Default Person");
        System.out.println("2- Enter Person Data");
        System.out.println("3- Exit");
        System.out.print("Choose: ");
        int choice = input.nextInt();
        input.nextLine();
        return choice;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Person p = null;

        while (true) {
            int choice = menu(input);

            if (choice == 3) { 
                System.out.println("Exiting...");
                break;
            }

            if (choice == 1) { 
                p = new Person("Ahmed", 20);
            } else if (choice == 2) { 
                System.out.print("Enter Name: ");
                String name = input.nextLine();
                System.out.print("Enter Age: ");
                int age = input.nextInt();
                input.nextLine();
                p = new Person(name, age);
            } else {
                System.out.println("Invalid choice, try again!");
                continue;
            }

            System.out.println("\nPerson Data:");
            p.display();

            System.out.println("1- Add another person");
            System.out.println("2- Exit");
            System.out.print("Choose: ");
            int next = input.nextInt();
            input.nextLine();

            if (next == 2) {
                break;
            } else if (next != 1) {
                System.out.println("Invalid choice, exiting...");
                break;
            }
        }

        System.out.println("\nTotal Objects created: " + Person.count);
        input.close();
    }
}