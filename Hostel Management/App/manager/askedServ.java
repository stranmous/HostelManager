package manager;

import BaseFrame.BaseFrame;
import sql.readSql;
import sql.writeSql;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class askedServ extends BaseFrame {
    JLabel l5, l6;
    JButton exitButton;
    JCheckBox[] checkBoxes;
    JLabel[] labels;

    public askedServ() {
        super("Asked Services", 500, 500);

        readSql rSql = new readSql();
        int y = 0;

        JPanel panel = new JPanel();
        panel.setPreferredSize(new Dimension(500, 500));
        panel.setLayout(null);

        JScrollPane scrollPane = new JScrollPane(panel);
        scrollPane.setBounds(0, 0, 485, 500);

        l5 = new JLabel("Hostelers Name");
        l5.setBounds(20, 40, 200, 20);
        l5.setFont(new Font("Times New Roman", Font.BOLD, 16));

        l6 = new JLabel("Services Asked");
        l6.setBounds(210, 40, 200, 20);
        l6.setFont(new Font("Times New Roman", Font.BOLD, 16));

        panel.add(l5);
        panel.add(l6);

        String[][] data = rSql.readServices();
        checkBoxes = new JCheckBox[data.length];
        labels = new JLabel[data.length];

        for (int i = 0; i < data.length; i++) {
            labels[i] = new JLabel(data[i][0]);

            JLabel l1 = new JLabel(data[i][0]);
            l1.setBounds(50, (y + 70), 50, 50);

            JLabel l2 = new JLabel(data[i][1]);
            l2.setBounds(190, (y + 70), 50, 50);

            JLabel l3 = new JLabel(data[i][2]);
            l3.setBounds(230, (y + 70), 50, 50);

            JLabel l4 = new JLabel(data[i][3]);
            l4.setBounds(270, (y + 70), 50, 50);

            checkBoxes[i] = new JCheckBox("Provided");
            checkBoxes[i].setBounds(340, (y + 70), 100, 50);
            checkBoxes[i].setFocusable(false);
            checkBoxes[i].addActionListener(this);

            panel.add(l1);
            panel.add(l2);
            panel.add(l3);
            panel.add(l4);
            panel.add(checkBoxes[i]);
            y += 50;
        }
        exitButton = createButton("Exit", 50, (y + 100), 100, 30);
        panel.add(exitButton);

        this.add(scrollPane);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        writeSql wSql = new writeSql();
        for (int i = 0; i < checkBoxes.length; i++) {
            if (ae.getSource() == checkBoxes[i] && checkBoxes[i].isSelected()) {
                wSql.writeServices(labels[i].getText());
                JOptionPane.showMessageDialog(this, "Done");
            }
        }
        if (ae.getSource() == exitButton) {
            dispose();
        }
    }
}