import hosteler.HostelerApp;
import manager.manager;
import sql.readSql;
import BaseFrame.BaseFrame;

import java.awt.*;
import java.awt.event.ActionEvent;
import javax.swing.*;

public class login extends BaseFrame {
    JTextField t1, t2;
    JButton b1;
    JRadioButton r1, r2;
    JLabel label1, label2;

    public login() {
        super("Login Page", 500, 500);

        label1 = new JLabel();
        label1.setText("Login Page");
        label1.setFont(new Font("Times New Roman", Font.BOLD, 30));
        label1.setForeground(Color.BLACK);
        label1.setBounds(100, 10, 200, 40);

        label2 = new JLabel();
        label2.setFont(new Font("Times New Roman", Font.BOLD, 15));
        label2.setForeground(Color.BLACK);
        label2.setBounds(100, 180, 250, 40);

        t1 = new JTextField(60);
        t2 = new JPasswordField(60);

        t1.setBounds(100, 60, 200, 30);
        t2.setBounds(100, 90, 200, 30);

        r1 = new JRadioButton("Manager");
        r2 = new JRadioButton("Hosteler");
        ButtonGroup group = new ButtonGroup();
        group.add(r1);
        group.add(r2);
        r1.setBounds(100, 120, 80, 30);
        r2.setBounds(190, 120, 80, 30);
        r1.addActionListener(this);
        r2.addActionListener(this);

        b1 = createButton("Login", 100, 150, 200, 30);

        this.add(t1);
        this.add(t2);
        this.add(b1);
        this.add(r1);
        this.add(r2);
        this.add(label1);
        this.add(label2);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == b1) {
            String uname = t1.getText();
            String pwd = t2.getText();
            readSql rsq = new readSql();

            if (r1.isSelected()) {
                if ((!uname.isEmpty()) && (!pwd.isEmpty())) {
                    if (uname.equals("admin") && pwd.equals("admin")) {
                        manager mgr = new manager();
                        mgr.setTitle("Manager Page");
                        mgr.setVisible(true);
                        dispose();
                    } else {
                        label2.setText("Invalid username or password");
                    }
                } else {
                    label2.setText("Username or password is empty");
                }
            } else if (r2.isSelected()) {
                if ((!uname.isEmpty()) && (!pwd.isEmpty())) {
                    if (rsq.readlog(uname, pwd)) {
                        HostelerApp hosteler = new HostelerApp(uname);
                        hosteler.setTitle("Hosteler Page");
                        hosteler.setVisible(true);
                        dispose();
                    } else {
                        label2.setText("Invalid username or password");
                    }
                } else {
                    label2.setText("Username or password is empty");
                }
            } else {
                label2.setText("Select Hosteler or Manager");
            }
        }
    }

    public static void main(String[] args) {
        login loginPage = new login();
        loginPage.setTitle("Login Page");
        loginPage.setVisible(true);
    }
}