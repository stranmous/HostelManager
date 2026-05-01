package hosteler;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class HostelerApp extends JFrame implements ActionListener {
    JLabel wel;
    JButton btnInfo, btnNotification, btnServices, btnRent, btnComplain, btnContact;
    String uname;

    public HostelerApp(String userName) {
        this.uname = userName;
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setSize(500, 500);
        this.setLayout(null);

        wel = new JLabel("Welcome To My Hostel");
        wel.setFont(new Font("Times New Roman", Font.BOLD, 30));
        wel.setBounds(50, 30, 400, 80);
        this.add(wel);

        btnInfo = createButton("User Information", 100, 120, 200, 30);
        btnNotification = createButton("Notifications", 100, 150, 200, 30);
        btnServices = createButton("Services", 100, 180, 200, 30);
        btnRent = createButton("Pay Rent", 100, 210, 200, 30);
        btnComplain = createButton("Complain", 100, 240, 200, 30);
        btnContact = createButton("Manager Contact", 100, 270, 200, 30);
        this.add(btnInfo);
        this.add(btnNotification);
        this.add(btnServices);
        this.add(btnRent);
        this.add(btnComplain);
        this.add(btnContact);
    }

    private JButton createButton(String text, int x, int y, int width, int height) {
        JButton button = new JButton(text);
        button.setBounds(x, y, width, height);
        button.setFocusable(false);
        button.addActionListener(this);
        return button;
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        Object source = ae.getSource();
        if (source == btnInfo) {
            openFrame(new InfoFrame(uname));
        } else if (source == btnNotification) {
            openFrame(new NotificationFrame());
        } else if (source == btnServices) {
            openFrame(new ServicesFrame(uname));
        } else if (source == btnRent) {
            openFrame(new RentFrame(uname));
        } else if (source == btnComplain) {
            openFrame(new ComplainFrame(uname));
        } else if (source == btnContact) {
            openFrame(new ContactFrame());
        }
    }

    private void openFrame(JFrame frame) {
        frame.setBounds(200, 50, 500, 500);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        HostelerApp hostelerApp = new HostelerApp("abbas");
        hostelerApp.setTitle("Hosteler Page");
        hostelerApp.setVisible(true);
    }
}
