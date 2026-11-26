/**
 * Custom checked exception thrown when a withdrawal is not allowed.
 * It extends Exception, so callers must handle or declare it.
 */
public class InsufficientFundsException extends Exception {

    /**
     * Creates the exception with a descriptive message.
     *
     * @param message explains why the withdrawal failed
     */
    public InsufficientFundsException(String message) {
        super(message);
    }
}
