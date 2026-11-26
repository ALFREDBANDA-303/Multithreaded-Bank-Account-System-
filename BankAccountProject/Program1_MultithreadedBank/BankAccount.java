/**
 * Represents a shared bank account used by multiple threads.
 * All balance-changing methods are synchronized to prevent race conditions.
 */
public class BankAccount {

    private final String accountHolderName;
    private double balance;

    /**
     * Creates a bank account with an account holder name and opening balance.
     *
     * @param accountHolderName the name of the account holder
     * @param openingBalance    the initial account balance
     */
    public BankAccount(String accountHolderName, double openingBalance) {
        this.accountHolderName = accountHolderName;
        this.balance = openingBalance;
    }

    /**
     * Deposits money into the account.
     * After depositing, waiting threads are notified that funds may be available.
     *
     * @param amount the amount to deposit
     */
    public synchronized void deposit(double amount) {
        balance += amount;
        System.out.printf("%s deposited MWK %.2f | New balance: MWK %.2f%n",
                Thread.currentThread().getName(), amount, balance);

        // Notify waiting withdrawer threads that the balance has changed.
        notifyAll();
    }

    /**
     * Withdraws money from the account.
     * If the amount exceeds the MWK 500,000 transaction limit, an exception is thrown.
     * If the balance is insufficient, the thread waits until a deposit is made.
     *
     * @param amount the amount to withdraw
     * @throws InsufficientFundsException if the withdrawal exceeds MWK 500,000
     * @throws InterruptedException       if the thread is interrupted while waiting
     */
    public synchronized void withdraw(double amount)
            throws InsufficientFundsException, InterruptedException {

        // Requirement: withdrawals above MWK 500,000 are not allowed.
        if (amount > 500000) {
            throw new InsufficientFundsException(
                    "Withdrawal of MWK " + String.format("%.2f", amount)
                            + " exceeds the MWK 500,000.00 limit.");
        }

        // Requirement: wait while funds are insufficient, using a while loop.
        while (balance < amount) {
            System.out.printf("%s wants to withdraw MWK %.2f but balance is MWK %.2f. Waiting for deposit...%n",
                    Thread.currentThread().getName(), amount, balance);
            wait();
        }

        balance -= amount;
        System.out.printf("%s withdrew MWK %.2f | New balance: MWK %.2f%n",
                Thread.currentThread().getName(), amount, balance);

        // Notify other threads that the account state has changed.
        notifyAll();
    }

    /**
     * Returns the account holder's name.
     *
     * @return account holder name
     */
    public synchronized String getAccountHolderName() {
        return accountHolderName;
    }

    /**
     * Returns the current account balance.
     *
     * @return current balance
     */
    public synchronized double getBalance() {
        return balance;
    }
}
