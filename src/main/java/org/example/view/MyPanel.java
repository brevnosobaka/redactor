package org.example.view;

import org.example.controller.Controller;
import org.example.model.MyShape;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Collection;

public class MyPanel extends JPanel {
    private Controller controller;

    public MyPanel() {

        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                controller.mousePressed(e.getPoint());
            }


        });
        addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                controller.mouseDragged(e.getPoint());
                repaint();
            }


        });
    }

    public void setController(Controller controller) {
        this.controller = controller;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (controller != null && controller.getModel() != null) {
            Graphics2D g2 = (Graphics2D) g;
            Collection<MyShape> list = controller.translate();
            for(MyShape s:list) s.draw(g2);

        }
    }
}


