/**
 * Depositor is a thread that deposits money into the shared bank account.
 * It extends Thread, as required by the assignment.
 */
public class Depositor extends Thread {

    private final BankAccount account;
    private final double[] depositAmounts;

    /**
     * Creates a depositor thread.
     *
     * @param account        the shared bank account
     * @param name           the thread name shown in output
     * @param depositAmounts the amounts to deposit in each transaction
     */
    public Depositor(BankAccount account, String name, double[] depositAmounts) {
        super(name); // Sets the thread name used by Thread.currentThread().getName()
        this.account = account;
        this.depositAmounts = depositAmounts;
    }

    /**
     * Performs deposit transactions one by one with a delay between them.
     */
    @Override
    public void run() {
        try {
            for (int i = 0; i < depositAmounts.length; i++) {
                double amount = depositAmounts[i];

                System.out.printf("%s is attempting to deposit MWK %.2f%n",
                        getName(), amount);

                // Deposit money into the shared synchronized account.
                account.deposit(amount);

                // Pause between transactions to simulate real processing time.
                Thread.sleep(1000);
            }

            System.out.printf("%s has completed all deposit transactions.%n", getName());

        } catch (InterruptedException e) {
            // Restore the interrupt status and report the interruption.
            Thread.currentThread().interrupt();
            System.out.printf("%s was interrupted while depositing.%n", getName());
        }
    }
}
