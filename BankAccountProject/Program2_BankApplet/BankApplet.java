import java.applet.Applet;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;

/**
 * BankApplet displays account holder and bank information received from HTML parameters.
 * This applet is designed for legacy applet viewers such as JDK 8 appletviewer.
 */
public class BankApplet extends Applet {

    private String accountHolderName;
    private String bankName;

    /**
     * Called when the applet is first loaded.
     * Reads parameters from the HTML <param> tags.
     */
    @Override
    public void init() {
        accountHolderName = getParameter("accountHolderName");
        bankName = getParameter("bankName");

        // Provide friendly defaults if parameters are missing.
        if (accountHolderName == null || accountHolderName.trim().isEmpty()) {
            accountHolderName = "Unknown Account Holder";
        }
        if (bankName == null || bankName.trim().isEmpty()) {
            bankName = "Unknown Bank";
        }

        setBackground(new Color(230, 242, 255));
        System.out.println("init(): Applet initialized.");
    }

    /**
     * Called when the applet becomes active.
     */
    @Override
    public void start() {
        System.out.println("start(): Applet started.");
    }

    /**
     * Called by the applet viewer to draw content on the screen.
     *
     * @param g the Graphics object used for drawing
     */
    @Override
    public void paint(Graphics g) {
        g.setColor(Color.BLUE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Bank Applet Information", 20, 40);

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.PLAIN, 16));
        g.drawString("Account Holder: " + accountHolderName, 20, 80);
        g.drawString("Bank Name: " + bankName, 20, 110);

        g.setFont(new Font("Arial", Font.ITALIC, 14));
        g.drawString("Applet lifecycle methods: init(), start(), stop(), destroy()", 20, 150);
    }

    /**
     * Called when the applet becomes inactive.
     */
    @Override
    public void stop() {
        System.out.println("stop(): Applet stopped.");
    }

    /**
     * Called when the applet is being removed from memory.
     */
    @Override
    public void destroy() {
        System.out.println("destroy(): Applet destroyed.");
    }
}
