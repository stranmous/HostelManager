package hosteler;

import BaseFrame.*;
import sql.*;
import java.awt.event.*;
import javax.swing.*;

class InfoFrame extends BaseFrame {
    InfoFrame(String username) {
        readSql rSql = new readSql();
        String[] info = rSql.readinfo(username);

        String[] labels = {
                "Name: " + info[0],
                "Age: " + info[1],
                "Contact Number: " + info[2],
                "Room Number: " + info[3],
                "Email Address: " + info[4],
                "Address: " + info[5]
        };

        int y = 60;
        for (String label : labels) {
            JLabel l = new JLabel(label);
            l.setBounds(50, y, 300, 30);
            this.add(l);
            y += 30;
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("Unimplemented method 'actionPerformed'");
    }
}