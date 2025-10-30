import java.awt.*;
import java.awt.event.*;

public class MultiplicationTable_24rp01885 extends Frame implements ActionListener {
    Label lblEnter;
    TextField txtNumber;
    Button btnDisplay;
    TextArea txtResult;

    public MultiplicationTable_24rp01885() {
        // Labels and text fields
        lblEnter = new Label("Enter a number:");
        txtNumber = new TextField();

        // Button
        btnDisplay = new Button("Display");
        btnDisplay.addActionListener(this);

        // Text area to show result
        txtResult = new TextArea();
        txtResult.setEditable(false);

        // Setting layout to null for absolute positioning
        setLayout(null);

        // Set bounds for components
        lblEnter.setBounds(50, 50, 120, 30);
        txtNumber.setBounds(180, 50, 100, 30);
        btnDisplay.setBounds(180, 100, 80, 30);
        txtResult.setBounds(50, 150, 300, 200);

        // Add components to frame
        add(lblEnter);
        add(txtNumber);
        add(btnDisplay);
        add(txtResult);

        // Frame settings
        setTitle("AWT PRATICE");
        setSize(400, 400);
        setVisible(true);

        // Close window properly
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                dispose();
            }
        });
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == btnDisplay) {
            try {
                int num = Integer.parseInt(txtNumber.getText());
                StringBuilder sb = new StringBuilder();
                sb.append("Multiplication Table for ").append(num).append("\n");
                sb.append("Project: MultiplicationTable - 24rp01885\n\n");

                for (int i = 1; i <= 10; i++) {
                    sb.append(num).append(" x ").append(i).append(" = ").append(num * i).append("\n");
                }

                txtResult.setText(sb.toString());
            } catch (NumberFormatException e) {
                txtResult.setText("Please enter a valid number!");
            }
        }
    }

    public static void main(String[] args) {
        new MultiplicationTable_24rp01885();
    }
}
