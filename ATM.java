import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ATM {

    private Map<String, Account> accounts = new HashMap<>();
    private Scanner sc = new Scanner(System.in);

    public ATM() {
        accounts.put("1001", new Account("1001", 1234, 50000));
        accounts.put("1002", new Account("1002", 4321, 30000));
    }

    public void start() {
        try {
            System.out.print("Enter Account Number: ");
            String accNo = sc.next();

            Account account = accounts.get(accNo);
            if (account == null)
                throw new Exception("Account not found");

            System.out.print("Enter PIN: ");
            int pin = sc.nextInt();

            if (!account.validatePin(pin))
                throw new InvalidPinException("Incorrect PIN");

            menu(account);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void menu(Account account) {
        while (true) {
            System.out.println("\n1. Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transaction History");
            System.out.println("5. Change PIN");
            System.out.println("6. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1:
                        System.out.println("Balance: ₹" + account.getBalance());
                        break;

                    case 2:
                        System.out.print("Amount: ");
                        account.deposit(sc.nextDouble());
                        System.out.println("Deposit Successful");
                        break;

                    case 3:
                        System.out.print("Amount: ");
                        account.withdraw(sc.nextDouble());
                        System.out.println("Withdraw Successful");
                        break;

                    case 4:
                        account.getTransactions()
                               .forEach(System.out::println);
                        break;

                    case 5:
                        System.out.print("New PIN: ");
                        account.changePin(sc.nextInt());
                        System.out.println("PIN Changed");
                        break;

                    case 6:
                        System.exit(0);

                    default:
                        System.out.println("Invalid option");
                }
            } catch (Exception e) {
                System.out.println("Transaction Failed: " + e.getMessage());
            }
        }
    }
}
