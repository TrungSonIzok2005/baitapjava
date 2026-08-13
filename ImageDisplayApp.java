package bai4;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.BorderLayout;
import java.net.URL;

public class ImageDisplayApp {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Image Display App");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLocationRelativeTo(null);  

        URL imageUrl = ImageDisplayApp.class.getResource("/images/sample.png");
        if (imageUrl == null) {
            JLabel errorLabel = new JLabel("Khong tim thay file anh: /images/sample.png", JLabel.CENTER);
            frame.add(errorLabel, BorderLayout.CENTER);
        } else {
            ImageIcon icon = new ImageIcon(imageUrl);
            JLabel imageLabel = new JLabel(icon, JLabel.CENTER);
            frame.add(imageLabel, BorderLayout.CENTER);
        }

        frame.setVisible(true);
    }
}
