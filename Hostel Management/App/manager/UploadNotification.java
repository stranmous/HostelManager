package manager;

import BaseFrame.BaseFrame;
import sql.writeSql;

import javax.swing.*;
import java.awt.event.ActionEvent;

public class UploadNotification extends BaseFrame {
    JTextArea textArea;
    JButton submitButton, exitButton;

    public UploadNotification() {
        super("Upload Notification", 500, 500);

        textArea = new JTextArea();
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setAutoscrolls(true);

        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setBounds(100, 55, 300, 150);

        submitButton = createButton("Submit", 210, 210, 80, 30);
        exitButton = createButton("Exit", 100, 210, 80, 30);

        this.add(scrollPane);
        this.add(submitButton);
        this.add(exitButton);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == submitButton) {
            String text = textArea.getText();
            writeSql wsq = new writeSql();
            wsq.writeNofications(text);
            JOptionPane.showMessageDialog(this, "Notification Uploaded");
            dispose();
        }
        if (ae.getSource() == exitButton) {
            dispose();
        }
    }
}