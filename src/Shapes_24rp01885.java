import java.awt.*;
import java.awt.event.*;

public class Shapes_24rp01885 extends Frame {

    Shapes_24rp01885() {

        // Frame size and layout
        setTitle("My shapes");
        setSize(400, 300);
        setLayout(new BorderLayout());

        // CENTER DRAW PANEL
        Panel drawPanel = new Panel() {
            public void paint(Graphics g) {
                g.setColor(new Color(150, 75, 0)); // brown color for shapes

                // Draw face circle
                g.drawOval(150, 100, 100, 100);

                // Eye
                g.fillOval(175, 130, 15, 15);
                g.fillOval(210, 130, 15, 15);

                // Smile (arc)
                g.drawArc(170, 160, 60, 20, 180, 180);
            }
        };
        drawPanel.setBackground(Color.WHITE);
        add(drawPanel, BorderLayout.CENTER);


        // Window close event
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new Shapes_24rp01885();
}
}