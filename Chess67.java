
import javax.swing.*;
import java.awt.*;

public class Chess67 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Chess");
        frame.setSize(500, 500); // sets dimension
        frame.setTitle("Chess Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        ImageIcon knightIcon = new ImageIcon("image.png");
        frame.setIconImage(knightIcon.getImage()); // changes icon of Frame;

    JPanel blackPanel = new JPanel();
    blackPanel.setBackground(Color.BLACK);
    }
}  