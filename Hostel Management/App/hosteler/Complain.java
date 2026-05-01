package hosteler;

import sql.*;
import BaseFrame.*;

import java.awt.event.*;
import javax.swing.*;

class ComplainFrame extends BaseFrame {
    private JTextArea textArea;
    private JButton b1, b2;
    private String uname;

    public ComplainFrame(String uname) {
        super("Complain", 500, 500);
        this.uname = uname;
        initializeComponents();
    }

    private void initializeComponents() {
        textArea = new JTextArea();
        textArea.setLineWrap(true);
        textArea.setBounds(100, 50, 200, 150);
        textArea.setWrapStyleWord(true);
        textArea.setAutoscrolls(true);

        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setBounds(100, 55, 200, 150);

        b1 = new JButton("Submit");
        b1.setBounds(220, 210, 80, 30);
        b1.setFocusable(false);
        b1.addActionListener(this);

        b2 = new JButton("Exit");
        b2.setBounds(100, 210, 80, 30);
        b2.setFocusable(false);
        b2.addActionListener(this);

        add(scrollPane);
        add(b1);
        add(b2);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == b1) {
            String text = textArea.getText();
            writeSql wsq = new writeSql();
            wsq.writeComplains(uname, text);

            JOptionPane.showMessageDialog(this, "Complain submitted");
            dispose();
        } else if (ae.getSource() == b2) {
            dispose();
        }
    }
}