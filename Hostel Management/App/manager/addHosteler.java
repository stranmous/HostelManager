package manager;

import BaseFrame.BaseFrame;
import sql.readSql;
import sql.writeSql;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class addHosteler extends BaseFrame {
    JTextField userName, age, pwd, name, contact, roomNumber, email, address;
    JLabel l1, l2, l3, l4, l5, l6, l7, l8, l9, l10;
    JButton nextButton, signUpButton;
    JFrame frame;

    public addHosteler() {
        super("Add Hosteler", 500, 500);

        l1 = new JLabel("User Name: ");
        l2 = new JLabel("Password: ");
        l9 = new JLabel();

        l1.setBounds(50, 60, 100, 30);
        l2.setBounds(50, 90, 100, 30);
        l9.setBounds(50, 200, 400, 30);

        userName = new JTextField(60);
        pwd = new JTextField(60);

        userName.setBounds(170, 60, 200, 30);
        pwd.setBounds(170, 90, 200, 30);

        nextButton = createButton("Next", 170, 150, 200, 30);

        this.add(l1);
        this.add(l2);
        this.add(l9);
        this.add(userName);
        this.add(pwd);
    }

    private void addUser() {
        frame = new JFrame();
        frame.setSize(500, 500);
        frame.setBounds(200, 100, 500, 500);
        frame.setLayout(null);

        l3 = new JLabel("Name: ");
        l4 = new JLabel("Age: ");
        l5 = new JLabel("Contact Number: ");
        l6 = new JLabel("Room Number: ");
        l7 = new JLabel("Email Address: ");
        l8 = new JLabel("Address: ");
        l10 = new JLabel();

        l3.setBounds(50, 60, 100, 30);
        l4.setBounds(50, 90, 100, 30);
        l5.setBounds(50, 120, 110, 30);
        l6.setBounds(50, 150, 100, 30);
        l7.setBounds(50, 180, 100, 30);
        l8.setBounds(50, 210, 100, 30);
        l10.setBounds(50, 310, 200, 30);

        name = new JTextField(60);
        age = new JTextField();
        age.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                char input = e.getKeyChar();
                if ((input < '0' || input > '9') && (input != '\b')) {
                    e.consume();
                }
            }
        });

        contact = new JTextField(60);
        contact.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                char input = e.getKeyChar();
                if ((input < '0' || input > '9') && (input != '\b')) {
                    e.consume();
                }
            }
        });

        roomNumber = new JTextField(60);
        roomNumber.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                char input = e.getKeyChar();
                if ((input < '0' || input > '9') && (input != '\b')) {
                    e.consume();
                }
            }
        });

        email = new JTextField(60);
        address = new JTextField(60);

        name.setBounds(170, 60, 200, 30);
        age.setBounds(170, 90, 200, 30);
        contact.setBounds(170, 120, 200, 30);
        roomNumber.setBounds(170, 150, 200, 30);
        email.setBounds(170, 180, 200, 30);
        address.setBounds(170, 210, 200, 30);

        signUpButton = createButton("SignUp", 130, 260, 200, 30);

        frame.add(l3);
        frame.add(l4);
        frame.add(l5);
        frame.add(l6);
        frame.add(l7);
        frame.add(l8);
        frame.add(l10);
        frame.add(name);
        frame.add(age);
        frame.add(contact);
        frame.add(roomNumber);
        frame.add(email);
        frame.add(address);
        frame.add(signUpButton);
        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == nextButton) {
            readSql rq = new readSql();
            boolean available = rq.readlog(userName.getText());
            if (!userName.getText().isEmpty() && !pwd.getText().isEmpty()) {
                if (available) {
                    l9.setText("Username is already taken. Try a different Username");
                } else {
                    dispose();
                    addUser();
                }
            } else {
                l9.setText("Username or Password Empty");
            }
        }

        if (ae.getSource() == signUpButton) {
            if (!name.getText().isEmpty() && !age.getText().isEmpty() && !contact.getText().isEmpty()
                    && !roomNumber.getText().isEmpty() && !email.getText().isEmpty() && !address.getText().isEmpty()) {
                writeSql wrs = new writeSql();
                wrs.writeHostelerInfo(userName.getText(), name.getText(), age.getText(), contact.getText(),
                        roomNumber.getText(), email.getText(), address.getText());
                wrs.writeHostelerLog(userName.getText(), pwd.getText());
                JOptionPane.showMessageDialog(this, "Registration Completed");
                frame.dispose();
            } else {
                l10.setText("All fields must be filled");
            }
        }
    }
}