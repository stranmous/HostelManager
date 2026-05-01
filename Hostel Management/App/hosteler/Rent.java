package hosteler;

import BaseFrame.*;
import sql.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class RentFrame extends BaseFrame {
    private JLabel l1, l2, l3;
    private JButton b1, b2;
    private JComboBox<String> comboBox;
    private JCheckBox checkBox;
    private String uname;

    public RentFrame(String uname) {
        super("Pay Rent", 500, 500);
        this.uname = uname;
        initializeComponents();
    }

    private void initializeComponents() {
        String txt = "Dear Hostelers,\r\n" + //
                "\r\n" + //
                "Kindly pay your rent directly to our bank accounts.While paying rent match the account number and title carefully with below mentioned details.\r\n"
                + //
                "\r\n" + //
                "Bank Details:\r\n" + //
                "\r\n" + //
                "Easypasia / JazzCash: 03331390228___\r\n" + //
                "Bank(HBL) : 270009319304930___\r\n" + //
                "Account Holder: Arsalan Qasim";

        l1 = new JLabel("<html>" + txt + "</html>");
        l1.setBounds(50, 20, 400, 130);
        l1.setHorizontalAlignment(SwingConstants.CENTER);
        l1.setVerticalAlignment(SwingConstants.CENTER);
        l1.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Color.BLACK));

        l2 = new JLabel("Select Month: ");
        l2.setBounds(50, 190, 100, 30);

        String[] months = { "January", "February", "March", "April", "May", "June", "July", "August", "September",
                "October", "November", "December" };

        comboBox = new JComboBox<>(months);
        comboBox.setBounds(180, 190, 80, 20);

        checkBox = new JCheckBox("Select after submitting rent");
        checkBox.setBounds(50, 230, 200, 20);
        checkBox.setFocusable(false);

        b1 = new JButton("Submit");
        b2 = new JButton("Exit");

        b1.setBounds(200, 280, 100, 30);
        b1.setFocusable(false);
        b2.setBounds(50, 280, 100, 30);
        b2.setFocusable(false);

        b1.addActionListener(this);
        b2.addActionListener(this);

        l3 = new JLabel();
        l3.setBounds(50, 330, 200, 20);

        add(l1);
        add(l2);
        add(l3);
        add(comboBox);
        add(checkBox);
        add(b1);
        add(b2);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        writeSql wsq = new writeSql();
        if (ae.getSource() == b1) {
            if (checkBox.isSelected()) {
                wsq.writeRent(uname, comboBox.getSelectedItem().toString());
                JOptionPane.showMessageDialog(this, "Rent Paid");
                dispose();
            } else {
                l3.setText("Kindly check the checkbox");
            }
        } else if (ae.getSource() == b2) {
            dispose();
        }
    }
}