package hosteler;

import BaseFrame.*;
import javax.swing.*;
import java.awt.event.ActionEvent;

class ContactFrame extends BaseFrame {
    private JLabel l1, l2, l3, l4;
    private JButton b1;

    public ContactFrame() {
        super("Contact Information", 500, 500);
        initializeComponents();
    }

    private void initializeComponents() {
        l1 = new JLabel("Hostel Manager Contact Information:");
        l1.setBounds(50, 60, 300, 30);

        l2 = new JLabel("Name: John Doe");
        l2.setBounds(50, 130, 200, 20);

        l3 = new JLabel("Phone: +1 123-456-7890");
        l3.setBounds(50, 150, 200, 20);

        l4 = new JLabel("Email: john.doe@example.com");
        l4.setBounds(50, 170, 200, 20);

        b1 = new JButton("Exit");
        b1.setBounds(50, 230, 100, 30);
        b1.setFocusable(false);
        b1.addActionListener(this);

        add(l1);
        add(l2);
        add(l3);
        add(l4);
        add(b1);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == b1) {
            dispose();
        }
    }
}