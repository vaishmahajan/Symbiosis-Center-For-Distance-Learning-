import java.awt.Frame;
import java.awt.Button;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class AWTExample extends Frame implements ActionListener {
    
    // Constructor to set up the window
    public AWTExample() {
        
        // 1. Set basic properties of the Frame
        setTitle("My First AWT Program");
        setSize(400, 150); // width, height
        setLayout(new FlowLayout()); // Arrange components left-to-right

        // 2. Create a component (Button)
        Button clickButton = new Button("Click Me!");
        
        // 3. Add the component to the Frame
        add(clickButton);

        // 4. Register the event listener (this class implements ActionListener)
        clickButton.addActionListener(this);

        // 5. Handle the window closing event (crucial for AWT/Swing)
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                dispose(); // Release resources
                System.exit(0); // Terminate the application
            }
        });

        // 6. Make the window visible
        setVisible(true);
    }

    // 7. Implement the actionPerformed method from the ActionListener interface
    // This code runs when the button is clicked
    @Override
    public void actionPerformed(ActionEvent e) {
        // When the button is clicked, change the frame's title
        setTitle("Button clicked! AWT is working.");
    }

    public static void main(String[] args) {
        new AWTExample();
    }
}