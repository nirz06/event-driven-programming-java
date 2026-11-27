import javax.swing.*;

public class FirstWindow {
    public static void main(String[] args) {
        // Schedule GUI creation on the Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(() -> {
            createAndShowWindow();
        });
    }

    private static void createAndShowWindow() {
        // 1. Create the main window
        JFrame frame = new JFrame("My First Swing App");

        // 2. Exit the JVM when the X button is clicked
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // 3. Set dimensions (width x height in pixels)
        frame.setSize(500, 400);

        // 4. Center the window on screen
        frame.setLocationRelativeTo(null);

        // 5. Make the window visible
        frame.setVisible(true);

        // Verify execution on the EDT
        System.out.println("Window created on thread: " + Thread.currentThread().getName());
    }
}