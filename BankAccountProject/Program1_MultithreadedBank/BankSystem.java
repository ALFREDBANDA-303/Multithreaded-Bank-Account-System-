import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Main class for Program 1: Multithreaded Bank Account System.
 * It reads user input, creates the shared account, starts threads, and waits for completion.
 */
public class BankSystem {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            // Read account details from the keyboard.
            System.out.print("Enter account holder name: ");
            String accountHolderName = scanner.nextLine().trim();

            if (accountHolderName.isEmpty()) {
                accountHolderName = "Unnamed Account Holder";
                System.out.println("No name entered. Using default name: " + accountHolderName);
            }

            System.out.print("Enter opening balance (MWK): ");
            double openingBalance = scanner.nextDouble();

            if (openingBalance < 0) {
                System.out.println("Opening balance cannot be negative. Using MWK 0.00.");
                openingBalance = 0;
            }

            // Create one shared BankAccount object for both threads.
            BankAccount account = new BankAccount(accountHolderName, openingBalance);

            System.out.println("\n=== Multithreaded Bank Account System ===");
            System.out.printf("Account Holder: %s%n", account.getAccountHolderName());
            System.out.printf("Opening Balance: MWK %.2f%n%n", account.getBalance());

            // Each thread performs at least five transactions.
            double[] depositAmounts = {120000, 80000, 60000, 90000, 50000};
            double[] withdrawAmounts = {150000, 600000, 70000, 50000, 30000};

            // Depositor extends Thread.
            Depositor depositor = new Depositor(account, "Depositor-Thread", depositAmounts);

            // Withdrawer implements Runnable, so it is passed to a Thread object.
            Withdrawer withdrawerTask = new Withdrawer(account, withdrawAmounts);
            Thread withdrawer = new Thread(withdrawerTask, "Withdrawer-Thread");

            // Assign different priorities to the threads.
            depositor.setPriority(Thread.MAX_PRIORITY);   // Priority 10
            withdrawer.setPriority(Thread.MIN_PRIORITY);  // Priority 1

            System.out.println("Thread priorities assigned:");
            System.out.println("Depositor-Thread priority: " + depositor.getPriority());
            System.out.println("Withdrawer-Thread priority: " + withdrawer.getPriority());
            System.out.println("\n--- Transactions Start ---\n");

            // Start both threads.
            depositor.start();
            withdrawer.start();

            // Main thread waits for both worker threads to finish.
            depositor.join();
            withdrawer.join();

            System.out.println("\n--- Transactions Complete ---");
            System.out.printf("Final balance for %s: MWK %.2f%n",
                    account.getAccountHolderName(), account.getBalance());

        } catch (InputMismatchException e) {
            // Handles invalid numeric input, such as typing text for the balance.
            System.out.println("Invalid input: Please enter a numeric value for the opening balance.");
        } catch (InterruptedException e) {
            // Handles interruption while main thread is waiting with join().
            Thread.currentThread().interrupt();
            System.out.println("Main thread was interrupted while waiting for transactions to finish.");
        } finally {
            // This message always displays, whether input succeeded or failed.
            System.out.println("Thank you for using the Multithreaded Bank Account System.");
            scanner.close();
        }
    }
}
