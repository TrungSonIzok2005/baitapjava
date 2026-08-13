package bai1;

import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.BorderLayout;

public class SimpleJFrame {

    public static void main(String[] args) {
        JFrame frame = new JFrame("My First Swing App");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLocationRelativeTo(null);

        JLabel label = new JLabel("Hello World", JLabel.CENTER);
        frame.add(label, BorderLayout.CENTER);

        frame.setVisible(true);
    }
}
