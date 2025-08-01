import java.util.ArrayList;
import java.util.Scanner;

public class BankSystem {
    private ArrayList<Customer> customers;

    public BankSystem() {
        this.customers = new ArrayList<>();
    }

    public void registerCustomer(String name, String userID, String password) {
        customers.add(new Customer(name, userID, password));
        System.out.println("Customer registered successfully!");
    }

    public Customer authenticateCustomer(String userID, String password) {
        for (Customer customer : customers) {
            if (customer.login(userID, password)) {
                return customer;
            }
        }
        return null;
    }

    public void showMenu(Customer customer) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome, " + customer.getName() + "!");
        System.out.println("1. Create Account");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Check Balance");
        System.out.println("5. Transaction History");
        System.out.println("6. Exit");

        while (true) {
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); 

            String accountNumber; 
            BankAccount account;

            switch (choice) {
                case 1:
                    System.out.print("Enter account number: ");
                    accountNumber = scanner.nextLine();
                    customer.addAccount(new BankAccount(accountNumber));
                    System.out.println("Account created successfully!");
                    break;

                case 2:
                    System.out.print("Enter account number: ");
                    accountNumber = scanner.nextLine();
                    account = customer.getAccount(accountNumber);
                    if (account != null) {
                        System.out.print("Enter amount to deposit: ");
                        double amount = scanner.nextDouble();
                        account.deposit(amount);
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter account number: ");
                    accountNumber = scanner.nextLine();
                    account = customer.getAccount(accountNumber);
                    if (account != null) {
                        System.out.print("Enter amount to withdraw: ");
                        double amount = scanner.nextDouble();
                        account.withdraw(amount);
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter account number: ");
                    accountNumber = scanner.nextLine();
                    account = customer.getAccount(accountNumber);
                    if (account != null) {
                        System.out.println("Balance: $" + account.getBalance());
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case 5:
                    System.out.print("Enter account number: ");
                    accountNumber = scanner.nextLine();
                    account = customer.getAccount(accountNumber);
                    if (account != null) {
                        account.printTransactionHistory();
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case 6:
                    System.out.println("Goodbye!");
                    return;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
