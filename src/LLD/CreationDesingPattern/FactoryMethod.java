package LLD.CreationDesingPattern;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Factory Method: Provide an interface to superclass for creating an object,
 * but allow subclasses to alter the type of object that will be created.
 *
 * Step 1 => The product declares the interface, which is common to all objects that can be produced by the creator &
 * its subclass.
 *
 * Step 2 => Concrete Products are different implementation of the product interface.
 *
 * Step 3 => The creator class declares the factory method that returns new product objects. It's important
 * that the return type of this method matches the product interface.
 * You can declare the factory as abstract to force all subclasses to implement their own version of the
 * method. As an alternative the base factory method can return some default product type.
 * Despite its name, product creation is not the primary responsibility of the creator class already has some core
 * business logic related to products. The factory method helps to decouple this logic from the concrete
 * product classes.
 *
 * Step 4 => Concrete Creator override the base factory method so it returns a diff type of product.
 */

interface Button {
    void render();
    void onClick();
}

/**
 * HTML button implementation.
 */
class HtmlButton implements Button {

    public void render() {
        System.out.println("<button>Test Button</button>");
        onClick();
    }

    public void onClick() {
        System.out.println("Click! Button says - 'Hello World! HTML BUTTON'");
    }
}

/**
 * Windows button implementation.
 */
class WindowsButton implements Button {
    JPanel panel = new JPanel();
    JFrame frame = new JFrame();
    JButton button;

    public void render() {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JLabel label = new JLabel("Hello World! 'Window BUTTON'");
        label.setOpaque(true);
        label.setBackground(new Color(235, 233, 126));
        label.setFont(new Font("Dialog", Font.BOLD, 44));
        label.setHorizontalAlignment(SwingConstants.CENTER);
        panel.setLayout(new FlowLayout(FlowLayout.CENTER));
        frame.getContentPane().add(panel);
        panel.add(label);
        onClick();
        panel.add(button);

        frame.setSize(320, 200);
        frame.setVisible(true);
        onClick();
    }

    public void onClick() {
        button = new JButton("Exit");
        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.setVisible(false);
                System.exit(0);
            }
        });
    }
}


/**
 * Base factory class. Note that "factory" is merely a role for the class. It
 * should have some core business logic which needs different products to be
 * created.
 */
abstract class Dialog {

    public void renderWindow() {
        // ... other code ...

        Button okButton = createButton();
        okButton.render();
    }

    /**
     * Subclasses will override this method in order to create specific button
     * objects.
     */
    public abstract Button createButton();
}


/**
 * HTML Dialog will produce HTML buttons.
 */
class HtmlDialog extends Dialog {

    @Override
    public Button createButton() {
        return new HtmlButton();
    }
}

/**
 * Windows Dialog will produce Windows buttons.
 */
class WindowsDialog extends Dialog {

    @Override
    public Button createButton() {
        return new WindowsButton();
    }
}
public class FactoryMethod {
    private static Dialog dialog;

    public static void main(String[] args) {
        configure();
        runBusinessLogic();
    }

    /**
     * The concrete factory is usually chosen depending on configuration or
     * environment options.
     */
    static void configure() {
        if (System.getProperty("os.name").equals("LINUX")) {
            dialog = new WindowsDialog();
        } else {
            dialog = new HtmlDialog();
        }
    }

    /**
     * All of the client code should work with factories and products through
     * abstract interfaces. This way it does not care which factory it works
     * with and what kind of product it returns.
     */
    static void runBusinessLogic() {
        dialog.renderWindow();
    }
}


