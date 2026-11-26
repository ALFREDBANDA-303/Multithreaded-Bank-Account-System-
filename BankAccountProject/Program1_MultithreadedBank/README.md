# Program 1: Multithreaded Bank Account System

## Overview
This program simulates a shared bank account accessed by two concurrent workers:
- **Depositor** — a thread created by extending `Thread`.
- **Withdrawer** — a task created by implementing `Runnable`.

It demonstrates multithreading, synchronization, inter-thread communication (`wait()`/`notifyAll()`), custom checked exceptions, thread priorities, `sleep()`, `join()`, and input handling with `try/catch/finally`.

## Files
| File | Description |
|------|-------------|
| `BankSystem.java` | Main class. Reads input, creates shared account, starts threads, waits with `join()`, displays final balance. |
| `BankAccount.java` | Shared account with synchronized `deposit()` and `withdraw()`, `wait()`/`notifyAll()`. |
| `InsufficientFundsException.java` | Custom checked exception for invalid withdrawals. |
| `Depositor.java` | Extends `Thread`; performs at least 5 deposits with `sleep()`. |
| `Withdrawer.java` | Implements `Runnable`; performs at least 5 withdrawals with `sleep()`. |

## Requirements Covered
- `BankAccount` stores account holder name and balance.
- `deposit(double amount)` and `withdraw(double amount)` are `synchronized`.
- `InsufficientFundsException` is a checked exception (`extends Exception`).
- `withdraw()` declares `throws InsufficientFundsException` and throws it when withdrawal exceeds **MWK 500,000**.
- Input read with `Scanner`; `InputMismatchException` handled with `try/catch/finally`; closing message displayed in `finally`.
- Depositor extends `Thread`; Withdrawer implements `Runnable`.
- Each thread performs at least 5 transactions.
- `Thread.sleep()` introduces delays.
- Different thread priorities assigned.
- Inter-thread communication uses `wait()` and `notifyAll()`.
- When balance is insufficient, withdrawer waits in a `while` loop until depositor deposits and notifies.
- Every deposit/withdrawal transaction is displayed.
- `join()` ensures main waits before printing final balance.

## Compile and Run (Windows CMD)

From the `Program1_MultithreadedBank` directory:

```cmd
javac *.java
java BankSystem
```

Or from the project root:

```cmd
cd BankAccountProject\Program1_MultithreadedBank
javac *.java
java BankSystem
```

## Sample Input
```text
Enter account holder name: Alice Banda
Enter opening balance (MWK): 100000
```

## Sample Output (interleaving may vary)
```text
Enter account holder name: Alice Banda
Enter opening balance (MWK): 100000

=== Multithreaded Bank Account System ===
Account Holder: Alice Banda
Opening Balance: MWK 100000.00

Thread priorities assigned:
Depositor-Thread priority: 10
Withdrawer-Thread priority: 1

--- Transactions Start ---

Depositor-Thread is attempting to deposit MWK 120000.00
Depositor-Thread deposited MWK 120000.00 | New balance: MWK 220000.00
Withdrawer-Thread is attempting to withdraw MWK 150000.00
Withdrawer-Thread withdrew MWK 150000.00 | New balance: MWK 70000.00
Withdrawer-Thread is attempting to withdraw MWK 600000.00
Withdrawer-Thread could not withdraw MWK 600000.00: Withdrawal of MWK 600000.00 exceeds the MWK 500,000.00 limit.
Depositor-Thread is attempting to deposit MWK 80000.00
Depositor-Thread deposited MWK 80000.00 | New balance: MWK 150000.00
Withdrawer-Thread is attempting to withdraw MWK 70000.00
Withdrawer-Thread withdrew MWK 70000.00 | New balance: MWK 80000.00
Depositor-Thread is attempting to deposit MWK 60000.00
Depositor-Thread deposited MWK 60000.00 | New balance: MWK 140000.00
Withdrawer-Thread is attempting to withdraw MWK 50000.00
Withdrawer-Thread withdrew MWK 50000.00 | New balance: MWK 90000.00
Depositor-Thread is attempting to deposit MWK 90000.00
Depositor-Thread deposited MWK 90000.00 | New balance: MWK 180000.00
Withdrawer-Thread is attempting to withdraw MWK 30000.00
Withdrawer-Thread withdrew MWK 30000.00 | New balance: MWK 150000.00
Depositor-Thread is attempting to deposit MWK 50000.00
Depositor-Thread deposited MWK 50000.00 | New balance: MWK 200000.00
Withdrawer-Thread has completed all withdrawal transactions.
Depositor-Thread has completed all deposit transactions.

--- Transactions Complete ---
Final balance for Alice Banda: MWK 200000.00
Thank you for using the Multithreaded Bank Account System.
```

> **Note:** Thread scheduling is nondeterministic. The order of lines may differ between runs, but synchronization ensures balance updates are safe and the final balance is consistent after both threads complete.

## Notes on Wait/Notify Behavior
If a withdrawal occurs when `balance < amount`, `BankAccount.withdraw()` enters:
```java
while (balance < amount) {
    wait();
}
```
The withdrawer releases the monitor and waits. When depositor calls `deposit()`, it updates balance and calls `notifyAll()`, waking waiting threads so they can recheck the condition. This prevents race conditions and missed notifications.
