/**
 * Withdrawer is a task that withdraws money from the shared bank account.
 * It implements Runnable, as required by the assignment.
 */
public class Withdrawer implements Runnable {

    private final BankAccount account;
    private final double[] withdrawAmounts;

    /**
     * Creates a withdrawer task.
     *
     * @param account         the shared bank account
     * @param withdrawAmounts the amounts to withdraw in each transaction
     */
    public Withdrawer(BankAccount account, double[] withdrawAmounts) {
        this.account = account;
        this.withdrawAmounts = withdrawAmounts;
    }

    /**
     * Performs withdrawal transactions one by one with a delay between them.
     */
    @Override
    public void run() {
        try {
            for (int i = 0; i < withdrawAmounts.length; i++) {
                double amount = withdrawAmounts[i];

                System.out.printf("%s is attempting to withdraw MWK %.2f%n",
                        Thread.currentThread().getName(), amount);

                try {
                    // Withdraw from the shared synchronized account.
                    account.withdraw(amount);
                } catch (InsufficientFundsException e) {
                    // Handle the business rule violation without stopping the thread.
                    System.out.printf("%s could not withdraw MWK %.2f: %s%n",
                            Thread.currentThread().getName(), amount, e.getMessage());
                }

                // Pause between transactions to simulate real processing time.
                Thread.sleep(800);
            }

            System.out.printf("%s has completed all withdrawal transactions.%n",
                    Thread.currentThread().getName());

        } catch (InterruptedException e) {
            // Restore the interrupt status and report the interruption.
            Thread.currentThread().interrupt();
            System.out.printf("%s was interrupted while withdrawing.%n",
                    Thread.currentThread().getName());
        }
    }
}
