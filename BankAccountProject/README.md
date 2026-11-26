# Multithreaded Bank Account System — Java Project

## Problem Statement
Develop a Java program that simulates a bank account shared between a depositor and a withdrawer. The system must demonstrate multithreading, synchronization, inter-thread communication, exception handling, thread priorities, and Java applet programming.

## Objectives
1. Model a shared bank account safely accessed by multiple threads.
2. Demonstrate thread creation using both `extends Thread` and `implements Runnable`.
3. Use `synchronized`, `wait()`, and `notifyAll()` for safe inter-thread coordination.
4. Implement a custom checked exception (`InsufficientFundsException`) with `throw` and `throws`.
5. Handle keyboard input validation using `Scanner`, `try/catch/finally`, and `InputMismatchException`.
6. Demonstrate thread priorities, `Thread.sleep()`, and `join()`.
7. Build a legacy Java applet that reads HTML `<param>` values and displays them with `paint()`.

## Proposed Solution
The project is split into two programs:

### Program 1: Multithreaded Bank Account System
- **`BankAccount`** holds shared state (`accountHolderName`, `balance`) and exposes synchronized `deposit()` and `withdraw()` methods.
- **`InsufficientFundsException`** is thrown when a withdrawal exceeds the MWK 500,000 transaction limit.
- **`Depositor`** extends `Thread` and performs 5 deposits.
- **`Withdrawer`** implements `Runnable` and performs 5 withdrawals.
- When balance is insufficient for a valid withdrawal amount, `withdraw()` calls `wait()` inside a `while` loop. After a deposit, `deposit()` calls `notifyAll()` so waiting withdrawers can recheck.
- **`BankSystem`** reads input with `Scanner`, creates one shared `BankAccount`, assigns different priorities, starts both threads, and uses `join()` before printing the final balance.

### Program 2: BankApplet
- **`BankApplet`** extends `java.applet.Applet`.
- `init()` reads `accountHolderName` and `bankName` using `getParameter()` from HTML `<param>` tags.
- `paint(Graphics g)` displays the values.
- Lifecycle methods `init()`, `start()`, `stop()`, and `destroy()` are included.
- `BankApplet.html` provides the applet markup for `appletviewer` (JDK 8).

## Directory Structure
```text
BankAccountProject/
├── Program1_MultithreadedBank/
│   ├── BankSystem.java
│   ├── BankAccount.java
│   ├── InsufficientFundsException.java
│   ├── Depositor.java
│   ├── Withdrawer.java
│   └── README.md
│
├── Program2_BankApplet/
│   ├── BankApplet.java
│   ├── BankApplet.html
│   └── README.md
│
└── README.md
```

## CMD Commands: Create Directory and Files on Windows

Open **Command Prompt** and run the following from the folder where you want the project:

```cmd
mkdir BankAccountProject
mkdir BankAccountProject\Program1_MultithreadedBank
mkdir BankAccountProject\Program2_BankApplet

type nul > BankAccountProject\README.md

type nul > BankAccountProject\Program1_MultithreadedBank\BankSystem.java
type nul > BankAccountProject\Program1_MultithreadedBank\BankAccount.java
type nul > BankAccountProject\Program1_MultithreadedBank\InsufficientFundsException.java
type nul > BankAccountProject\Program1_MultithreadedBank\Depositor.java
type nul > BankAccountProject\Program1_MultithreadedBank\Withdrawer.java
type nul > BankAccountProject\Program1_MultithreadedBank\README.md

type nul > BankAccountProject\Program2_BankApplet\BankApplet.java
type nul > BankAccountProject\Program2_BankApplet\BankApplet.html
type nul > BankAccountProject\Program2_BankApplet\README.md
```

After creating the empty files, copy the source code from this project into the corresponding files.

> **Tip:** You can also create files with Notepad, e.g. `notepad BankAccountProject\Program1_MultithreadedBank\BankSystem.java`.

## CMD Commands: Compile and Run Program 1

```cmd
cd BankAccountProject\Program1_MultithreadedBank
javac *.java
java BankSystem
```

Expected input prompts:
```text
Enter account holder name: Alice Banda
Enter opening balance (MWK): 100000
```

## Instructions: Compile and Run Program 2 with JDK 8 and `appletviewer`

Java applets are **deprecated in Java 9** and **removed from modern browsers/modern JDK applet support**. Use JDK 8.

1. Install **JDK 8** (Oracle JDK 8u202 or another JDK 8 build).
2. Open CMD and go to Program 2:
   ```cmd
   cd BankAccountProject\Program2_BankApplet
   ```
3. Compile with JDK 8:
   ```cmd
   javac BankApplet.java
   ```
   If JDK 8 is not on PATH, use its full path:
   ```cmd
   "C:\Program Files\Java\jdk1.8.0_202\bin\javac.exe" BankApplet.java
   ```
4. Run with appletviewer:
   ```cmd
   appletviewer BankApplet.html
   ```
   Or full path:
   ```cmd
   "C:\Program Files\Java\jdk1.8.0_202\bin\appletviewer.exe" BankApplet.html
   ```
5. The applet window should display the account holder name and bank name passed from `<param>` tags. The console shows lifecycle method messages.

## Sample Program Output (Program 1)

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

> Thread interleaving may vary from run to run. Synchronization guarantees that balance updates are not corrupted.

## Algorithm (Program 1)

1. **Start**
2. Read `accountHolderName` and `openingBalance` from keyboard using `Scanner`.
3. If input is invalid (`InputMismatchException`), show error and go to `finally`.
4. Create `BankAccount` with name and opening balance.
5. Create `Depositor` thread (extends `Thread`) with 5 deposit amounts.
6. Create `Withdrawer` task (implements `Runnable`) with 5 withdrawal amounts; wrap in `Thread`.
7. Set different priorities for depositor and withdrawer.
8. Start both threads.
9. **Depositor run:** for each amount, attempt deposit, call synchronized `deposit()`, `sleep()`.
10. **Withdrawer run:** for each amount, attempt withdrawal, call synchronized `withdraw()`.
11. **withdraw():** if `amount > 500000`, `throw InsufficientFundsException`; while `balance < amount`, print waiting message and `wait()`; deduct balance, print transaction, `notifyAll()`.
12. **deposit():** add amount, print transaction, `notifyAll()`.
13. Main thread calls `join()` on both threads.
14. Display final balance.
15. `finally` prints closing message and closes scanner.
16. **End**

## Flowchart (Multithreaded Banking Process)

```mermaid
flowchart TD
    A([Start]) --> B[Read account holder name and opening balance using Scanner]
    B --> C{Valid numeric input?}
    C -- No --> D[Catch InputMismatchException\nDisplay error message]
    D --> Z[finally: Display closing message\nClose Scanner]
    Z --> END([End])

    C -- Yes --> E[Create shared BankAccount object]
    E --> F[Create Depositor extends Thread\nCreate Withdrawer implements Runnable]
    F --> G[Set different thread priorities]
    G --> H[Start depositor.start and withdrawer.start]
    H --> I[Main thread calls join on both threads]

    H --> J[Depositor Thread]
    J --> J1{More deposit transactions?}
    J1 -- Yes --> J2[account.deposit amount]
    J2 --> J3[synchronized deposit:\nbalance += amount\nprint transaction\nnotifyAll]
    J3 --> J4[Thread.sleep]
    J4 --> J1
    J1 -- No --> J5[Depositor finished]

    H --> K[Withdrawer Thread]
    K --> K1{More withdrawal transactions?}
    K1 -- Yes --> K2[account.withdraw amount]
    K2 --> K3{synchronized withdraw}
    K3 --> K4{amount > MWK 500000?}
    K4 -- Yes --> K5[throw InsufficientFundsException]
    K5 --> K6[Catch and display error]
    K6 --> K9[Thread.sleep]
    K4 -- No --> K7{balance < amount?}
    K7 -- Yes --> K8[Print waiting message\nwait\nrecheck while loop]
    K8 --> K7
    K7 -- No --> K10[balance -= amount\nprint transaction\nnotifyAll]
    K10 --> K9
    K9 --> K1
    K1 -- No --> K11[Withdrawer finished]

    J5 --> L{Both threads joined?}
    K11 --> L
    I --> L
    L -- Yes --> M[Display final balance]
    M --> Z
```

## Detailed Beginner-Friendly Explanation

### Program 1 Classes and Methods

#### `InsufficientFundsException.java`
- **Class type:** Custom checked exception.
- **`extends Exception`:** Makes it checked. The compiler forces callers to handle or declare it.
- **Constructor `InsufficientFundsException(String message)`:** Calls `super(message)` to store the error message.

#### `BankAccount.java`
- **Fields:**
  - `accountHolderName` (`String`) — who owns the account.
  - `balance` (`double`) — current money in account.
- **Constructor:** Sets initial name and balance.
- **`deposit(double amount)` (`synchronized`):** Adds money, prints the transaction, calls `notifyAll()` to wake threads waiting in `withdraw()`.
- **`withdraw(double amount)` (`synchronized`, `throws InsufficientFundsException, InterruptedException`):**
  - Checks MWK 500,000 limit; if exceeded, `throw`s `InsufficientFundsException`.
  - Uses `while (balance < amount) { wait(); }` to wait until enough money is deposited. `while` is important because the thread must recheck after waking.
  - Deducts amount, prints transaction, calls `notifyAll()`.
- **`getAccountHolderName()` / `getBalance()`:** Synchronized getters for safe access.

#### `Depositor.java`
- **`extends Thread`:** Depositor is a thread type.
- **`super(name)`:** Sets thread name for readable logs.
- **`run()`:** Contains code executed when `start()` is called. Loops through 5 amounts, deposits, sleeps 1s. Handles `InterruptedException` and restores interrupt status.

#### `Withdrawer.java`
- **`implements Runnable`:** Defines a task to run in a thread.
- **`run()`:** Loops through 5 amounts, attempts withdrawal, catches `InsufficientFundsException` per transaction so other transactions continue, sleeps 800ms. Handles `InterruptedException`.

#### `BankSystem.java`
- **`main`:** Program entry point.
- **`Scanner`:** Reads keyboard input. `nextLine()` for name, `nextDouble()` for balance.
- **`try/catch/finally`:** `try` runs normal flow; `catch (InputMismatchException e)` handles bad numeric input; `finally` always runs and prints closing message.
- **Shared object:** Same `BankAccount` instance passed to depositor and withdrawer.
- **Thread priorities:** `setPriority(Thread.MAX_PRIORITY)` and `setPriority(Thread.MIN_PRIORITY)`. Priority influences scheduling but does not guarantee execution order.
- **`start()`:** Begins thread execution.
- **`join()`:** Main thread waits until worker threads finish before printing final balance.

### Program 2 Classes and Methods

#### `BankApplet.java`
- **`extends Applet`:** Legacy AWT applet class.
- **`init()`:** Called once when applet loads. Uses `getParameter("accountHolderName")` and `getParameter("bankName")` to read HTML `<param>` values.
- **`start()`:** Called when applet becomes active (e.g., page viewed).
- **`paint(Graphics g)`:** Called to draw UI. Uses `drawString()` to display account holder and bank name.
- **`stop()`:** Called when applet becomes inactive.
- **`destroy()`:** Called before applet is removed from memory.

#### `BankApplet.html`
- **`<applet code="BankApplet.class" width="500" height="220">`:** Embeds the compiled applet.
- **`<param name="..." value="...">`:** Passes values to `getParameter()`.

### Key Java Concepts Used

| Concept | Where Used | Explanation |
|---------|------------|-------------|
| **Class/Object** | All files | Classes define blueprints; objects are instances like `new BankAccount(...)`. |
| **Encapsulation** | `BankAccount` | Fields are `private`; access through methods. |
| **Checked Exception** | `InsufficientFundsException` | Extends `Exception`; must be declared/handled. |
| **`throw` / `throws`** | `BankAccount.withdraw` | `throws` declares; `throw` raises the exception. |
| **`try/catch/finally`** | `BankSystem`, `Withdrawer` | Handles errors; `finally` always executes. |
| **`InputMismatchException`** | `BankSystem` | Thrown by `Scanner` when input type is wrong. |
| **Multithreading** | Depositor/Withdrawer | Multiple threads run concurrently. |
| **`extends Thread`** | `Depositor` | One way to create a thread. |
| **`implements Runnable`** | `Withdrawer` | Preferred task-based way; passed to `Thread`. |
| **`synchronized`** | `BankAccount` | Prevents race conditions on shared balance. |
| **`wait()`** | `withdraw()` | Releases lock and waits for notification. |
| **`notifyAll()`** | `deposit()`/`withdraw()` | Wakes waiting threads. |
| **`while` around `wait()`** | `withdraw()` | Rechecks condition after wakeup. |
| **`Thread.sleep()`** | Depositor/Withdrawer | Pauses thread to simulate delay. |
| **Thread priority** | `BankSystem` | Scheduler hint: `MIN_PRIORITY`/`MAX_PRIORITY`. |
| **`join()`** | `BankSystem` | Main waits for worker completion. |
| **Applet lifecycle** | `BankApplet` | `init`, `start`, `paint`, `stop`, `destroy`. |
| **`getParameter()`** | `BankApplet.init` | Reads HTML `<param>` values. |

## Notes
- The 500,000 MWK limit is enforced by throwing `InsufficientFundsException`.
- Insufficient balance (amount <= 500,000 but > balance) causes withdrawer to wait until deposit notifies.
- Output order may vary because thread scheduling is nondeterministic; balance integrity is protected by synchronization.
