import java.util.*;

class BankAccount {
    int accountNumber;
    String username;
    double balance;

    BankAccount(int accountNumber, String username, double balance) {
        this.accountNumber = accountNumber;
        this.username = username;
        this.balance = balance;
    }

    public String toString() {
        return username + " – Balance: " + balance;
    }
}

public class Main {
    static Scanner sc = new Scanner(System.in);
    static LinkedList<BankAccount> accounts = new LinkedList<>();
    static Stack<String> history = new Stack<>();

    static Queue<String> billQueue = new LinkedList<>();
    static Queue<BankAccount> accountRequests = new LinkedList<>();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1 – Enter Bank");
            System.out.println("2 – Enter ATM");
            System.out.println("3 – Admin Area");
            System.out.println("4 – Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> bankMenu();
                case 2 -> atmMenu();
                case 3 -> adminMenu();
                case 4 -> {
                    System.out.println("Bye!");
                    return;
                }
            }
        }
    }

    static void bankMenu() {
        System.out.println("\n1 – Request account");
        System.out.println("2 – Deposit");
        System.out.println("3 – Withdraw");

        int choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {
            case 1 -> {
                System.out.print("Enter username: ");
                String name = sc.nextLine();
                accountRequests.add(new BankAccount(0, name, 0));
                System.out.println("Request added");
            }

            case 2 -> deposit();
            case 3 -> withdraw();
        }
    }

    static void atmMenu() {
        System.out.print("Enter username: ");
        sc.nextLine();
        String name = sc.nextLine();

        BankAccount acc = findAccount(name);

        if (acc == null) {
            System.out.println("Not found");
            return;
        }

        System.out.println("Balance: " + acc.balance);

        System.out.println("Withdraw amount:");
        double money = sc.nextDouble();

        if (money <= acc.balance) {
            acc.balance -= money;
            history.push("Withdraw " + money + " from " + name);
            System.out.println("Success");
        }
    }

    static void adminMenu() {
        System.out.println("\n1 – Process account request");
        System.out.println("2 – View bills");

        int choice = sc.nextInt();

        switch (choice) {
            case 1 -> {
                if (!accountRequests.isEmpty()) {
                    BankAccount acc = accountRequests.poll();
                    acc.accountNumber = accounts.size() + 1;
                    accounts.add(acc);
                    System.out.println("Account created: " + acc.username);
                }
            }

            case 2 -> {
                System.out.println("Bills: " + billQueue);
            }
        }
    }

    static BankAccount findAccount(String name) {
        for (BankAccount acc : accounts) {
            if (acc.username.equals(name)) {
                return acc;
            }
        }
        return null;
    }

    static void deposit() {
        System.out.print("Enter username: ");
        sc.nextLine();
        String name = sc.nextLine();

        BankAccount acc = findAccount(name);

        if (acc != null) {
            System.out.print("Deposit: ");
            double money = sc.nextDouble();
            acc.balance += money;

            history.push("Deposit " + money + " to " + name);

            System.out.println("New balance: " + acc.balance);
        }
    }

    static void withdraw() {
        System.out.print("Enter username: ");
        sc.nextLine();
        String name = sc.nextLine();

        BankAccount acc = findAccount(name);

        if (acc != null) {
            System.out.print("Withdraw: ");
            double money = sc.nextDouble();

            if (money <= acc.balance) {
                acc.balance -= money;

                history.push("Withdraw " + money + " from " + name);

                System.out.println("New balance: " + acc.balance);
            }
        }
    }
}