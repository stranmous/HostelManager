package BaseFrame;

import javax.swing.*;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public abstract class BaseFrame extends JFrame implements ActionListener {
    public BaseFrame(String title, int width, int height) {
        setTitle(title);
        setSize(width, height);
        setLayout(null);
        setLocationRelativeTo(null);
    }

    public BaseFrame() {
        setSize(500, 500);
        setLayout(null);
    }

    protected JButton createButton(String text, int x, int y, int width, int height) {
        JButton button = new JButton(text);
        button.setBounds(x, y, width, height);
        button.setFocusable(false);
        button.addActionListener(this);
        add(button);
        return button;
    }

    @Override
    public abstract void actionPerformed(ActionEvent ae);
}