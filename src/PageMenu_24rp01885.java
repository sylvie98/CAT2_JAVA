import java.awt.*;
import java.awt.event.*;

public class PageMenu_24rp01885 extends Frame implements ActionListener {

    // Menu components
    MenuBar mb;
    Menu pages, edit, help;
    MenuItem login, student;

    // Panels for pages
    Panel loginPanel, studentPanel;

    public PageMenu_24rp01885() {

        // Menu Bar
        mb = new MenuBar();

        //   Menu
        pages = new Menu("Pages");//pages menu
        edit = new Menu("Edit");// edit menu
        help = new Menu("Help");//help menu
        login = new MenuItem("Login");
        student = new MenuItem("Student");
        pages.add(login);
        pages.add(student);

        // Add menus to menu bar
        mb.add(pages);
        mb.add(edit);
        mb.add(help);

        setMenuBar(mb);

        // Add action listeners
        login.addActionListener(this);
        student.addActionListener(this);


        // Login Page
        loginPanel = new Panel(null);

        Label userLabel = new Label("Username:");
        TextField userField = new TextField();
        Label passLabel = new Label("Password:");
        TextField passField = new TextField();
        passField.setEchoChar('*');
        Button loginBtn = new Button("Login");

        userLabel.setBounds(70, 60, 80, 30);
        userField.setBounds(160, 60, 120, 30);
        passLabel.setBounds(70, 100, 80, 30);
        passField.setBounds(160, 100, 120, 30);
        loginBtn.setBounds(160, 150, 80, 30);

        loginPanel.add(userLabel);
        loginPanel.add(userField);
        loginPanel.add(passLabel);
        loginPanel.add(passField);
        loginPanel.add(loginBtn);

        //Student Page
        studentPanel = new Panel(null);
        Label info = new Label("Full Name: sylvie Masengesho  Reg No: 24rp01885");
        info.setBounds(30, 100, 350, 30);
        studentPanel.add(info);

        // Frame Settings
        add(loginPanel); // Show login page first
        setTitle("AWT MENU Practice");
        setSize(450, 300);
        setLayout(new BorderLayout());
        setVisible(true);

        // Close window
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }

    // Handle menu actions
    public void actionPerformed(ActionEvent e) {
        removeAll();  // clear current page
        setMenuBar(mb); // keep menu bar visible

        if (e.getSource() == login) {
            add(loginPanel);
        } else if (e.getSource() == student) {
            add(studentPanel);
        }

        validate();
        repaint();
    }

}
