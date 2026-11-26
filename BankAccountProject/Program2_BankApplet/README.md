# Program 2: BankApplet

## Overview
`BankApplet` is a legacy Java applet that receives account holder and bank name from HTML `<param>` tags, reads them with `getParameter()`, and displays them using `paint(Graphics g)`. It includes all required applet lifecycle methods: `init()`, `start()`, `stop()`, and `destroy()`.

## Files
| File | Description |
|------|-------------|
| `BankApplet.java` | Applet class extending `java.applet.Applet`. |
| `BankApplet.html` | HTML page that embeds the applet and passes parameters. |

## How It Works
1. **HTML parameters**: `BankApplet.html` contains `<param name="accountHolderName" ...>` and `<param name="bankName" ...>`.
2. **`init()`**: Called when applet loads. Reads parameters via `getParameter("accountHolderName")` and `getParameter("bankName")`.
3. **`start()`**: Called when applet becomes active.
4. **`paint(Graphics g)`**: Draws the account holder name and bank name in the applet window.
5. **`stop()`**: Called when applet becomes inactive.
6. **`destroy()`**: Called when applet is removed from memory.

## Compile and Run with JDK 8 and `appletviewer`

> **Important:** Java applets were deprecated in Java 9 and removed from modern JDKs/browsers. Use **JDK 8** with `appletviewer`.

### 1. Install JDK 8
- Download JDK 8 (e.g., Oracle JDK 8 or Temurin 8) and install it.
- Note the install path, for example: `C:\Program Files\Java\jdk1.8.0_202\bin`.

### 2. Open CMD in the Program 2 directory
```cmd
cd BankAccountProject\Program2_BankApplet
```

### 3. Compile with JDK 8 `javac`
If JDK 8 is on your PATH:
```cmd
javac BankApplet.java
```

If you need to use a specific JDK 8 installation:
```cmd
"C:\Program Files\Java\jdk1.8.0_202\bin\javac.exe" BankApplet.java
```

This produces `BankApplet.class`.

### 4. Run with `appletviewer`
```cmd
appletviewer BankApplet.html
```

Or with full path:
```cmd
"C:\Program Files\Java\jdk1.8.0_202\bin\appletviewer.exe" BankApplet.html
```

### 5. Expected behavior
- An applet viewer window opens (500x220).
- It displays:
  - `Bank Applet Information`
  - `Account Holder: Alice Banda`
  - `Bank Name: National Bank of Malawi`
- The console prints lifecycle messages such as `init(): Applet initialized.` and `start(): Applet started.`. Closing the viewer triggers `stop()` and `destroy()` messages.

## Why `appletviewer`?
Modern browsers and modern Java versions no longer support the Applet API. `appletviewer` is a legacy tool included with JDK 8 that can load an HTML file containing an `<applet>` tag and run the applet outside a browser.
