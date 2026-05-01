package manager;

import BaseFrame.BaseFrame;
import sql.readSql;
import sql.writeSql;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class seeComplain extends BaseFrame {
    JLabel l5, l6;
    JButton exitButton;
    JCheckBox[] checkBoxes;
    JLabel[] labels;

    public seeComplain() {
        super("See Complains", 500, 500);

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

        l6 = new JLabel("Complaines");
        l6.setBounds(210, 40, 200, 20);
        l6.setFont(new Font("Times New Roman", Font.BOLD, 16));

        panel.add(l5);
        panel.add(l6);

        String[][] data = rSql.readComplains();
        checkBoxes = new JCheckBox[data.length];
        labels = new JLabel[data.length];

        for (int i = 0; i < data.length; i++) {
            labels[i] = new JLabel(data[i][1]);

            JLabel l1 = new JLabel("<html>" + data[i][0] + "</html>");
            l1.setBounds(30, (y + 70), 50, 150);

            JLabel l2 = new JLabel("<html>" + data[i][1] + "</html>");
            l2.setBounds(80, (y + 70), 290, 150);

            checkBoxes[i] = new JCheckBox("Solved");
            checkBoxes[i].setBounds(380, (y + 70), 100, 150);
            checkBoxes[i].setFocusable(false);
            checkBoxes[i].addActionListener(this);

            panel.add(l1);
            panel.add(l2);
            panel.add(checkBoxes[i]);
            y += 120;
        }
        exitButton = createButton("Exit", 50, (y + 120), 100, 30);

        panel.add(exitButton);

        this.add(scrollPane);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        writeSql wSql = new writeSql();
        for (int i = 0; i < checkBoxes.length; i++) {
            if (ae.getSource() == checkBoxes[i] && checkBoxes[i].isSelected()) {
                wSql.writeComplains(labels[i].getText());
                JOptionPane.showMessageDialog(this, "Done");
            }
        }
        if (ae.getSource() == exitButton) {
            dispose();
        }
    }
}