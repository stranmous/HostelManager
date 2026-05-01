package manager;

import BaseFrame.BaseFrame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class manager extends BaseFrame {
    JLabel wel;
    JButton addHostelerButton, uploadNotificationButton, askedServicesButton, seeRentButton, seeComplainButton;

    public manager() {
        super("Manager's Page", 500, 500);

        wel = new JLabel("Manager's Page");
        wel.setFont(new Font("Times New Roman", Font.BOLD, 30));
        wel.setForeground(Color.BLACK);
        wel.setBounds(100, 30, 400, 80);

        addHostelerButton = createButton("Add Hosteler", 100, 120, 200, 30);
        uploadNotificationButton = createButton("Upload Notification", 100, 150, 200, 30);
        askedServicesButton = createButton("Asked Services", 100, 180, 200, 30);
        seeRentButton = createButton("See Rent", 100, 210, 200, 30);
        seeComplainButton = createButton("See Complain", 100, 240, 200, 30);

        this.add(wel);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == addHostelerButton) {
            addHosteler info = new addHosteler();
            info.setVisible(true);
        }

        if (ae.getSource() == uploadNotificationButton) {
            UploadNotification upNoti = new UploadNotification();
            upNoti.setVisible(true);
        }

        if (ae.getSource() == askedServicesButton) {
            askedServ askedServ = new askedServ();
            askedServ.setVisible(true);
        }

        if (ae.getSource() == seeRentButton) {
            seeRent seeRent = new seeRent();
            seeRent.setVisible(true);
        }

        if (ae.getSource() == seeComplainButton) {
            seeComplain seeComplain = new seeComplain();
            seeComplain.setVisible(true);
        }
    }

    public static void main(String[] args) {
        manager hosteler = new manager();
        hosteler.setTitle("Hosteler Page");
        hosteler.setVisible(true);
    }
}