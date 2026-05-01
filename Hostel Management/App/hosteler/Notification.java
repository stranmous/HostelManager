package hosteler;

import BaseFrame.*;
import sql.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class NotificationFrame extends BaseFrame {
    NotificationFrame() {
        super();
        readSql rSql = new readSql();
        JPanel panel = new JPanel();
        panel.setPreferredSize(new Dimension(500, 1000));
        panel.setLayout(null);

        JScrollPane scrollPane = new JScrollPane(panel);
        scrollPane.setBounds(0, 0, 485, 500);
        this.add(scrollPane);

        String[] data = rSql.readNotification();
        int y = 0;
        for (String text : data) {
            JLabel l1 = new JLabel("<html>" + text + "</html>");
            l1.setBounds(50, (y + 60), 400, 130);
            l1.setHorizontalAlignment(SwingConstants.CENTER);
            l1.setVerticalAlignment(SwingConstants.CENTER);
            l1.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Color.BLACK));
            panel.add(l1);
            y += 140;
        }
        this.setLocationRelativeTo(null);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("Unimplemented method 'actionPerformed'");
    }
}