package hosteler;

import BaseFrame.*;
import sql.*;
import java.awt.event.*;
import javax.swing.*;

class ServicesFrame extends BaseFrame {
    private JButton b1, b2, b3, b4;
    private String uname;

    public ServicesFrame(String uname) {
        super("Services", 500, 500);
        this.uname = uname;
        initializeComponents();
    }

    private void initializeComponents() {
        b1 = new JButton("Request a meal");
        b2 = new JButton("Request a washcloth");
        b3 = new JButton("Request room cleaning");
        b4 = new JButton("Exit");

        b1.setFocusable(false);
        b2.setFocusable(false);
        b3.setFocusable(false);
        b4.setFocusable(false);

        b1.setBounds(100, 60, 300, 40);
        b2.setBounds(100, 110, 300, 40);
        b3.setBounds(100, 160, 300, 40);
        b4.setBounds(190, 220, 100, 30);

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);

        add(b1);
        add(b2);
        add(b3);
        add(b4);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        writeSql wSql = new writeSql();
        if (ae.getSource() == b1) {
            wSql.writeServices(uname, "meal");
            JOptionPane.showMessageDialog(this, "Your meal will be provided soon");
        } else if (ae.getSource() == b2) {
            wSql.writeServices(uname, "cloth");
            JOptionPane.showMessageDialog(this, "The laundryman is sent to your room");
        } else if (ae.getSource() == b3) {
            wSql.writeServices(uname, "clean");
            JOptionPane.showMessageDialog(this, "The cleaner is sent to your room");
        } else if (ae.getSource() == b4) {
            dispose();
        }
    }
}
