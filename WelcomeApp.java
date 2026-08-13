package bai2;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class WelcomeApp {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Welcome");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 200);
        frame.setLocationRelativeTo(null);

        JOptionPane.showMessageDialog(
                frame,
                "Welcome to Java Swing",
                "Welcome",
                JOptionPane.INFORMATION_MESSAGE
        );

        System.exit(0);
    }
}
