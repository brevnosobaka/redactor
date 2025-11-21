package org.example.view;

import org.example.controller.Action.ActionDraw;
import org.example.controller.Action.ActionMove;
import org.example.controller.Controller;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MyFrame extends JFrame {
    private MyPanel myPanel;
    Controller controller;


    public MyFrame(MyPanel myPanel, Controller c) {
        this.myPanel = myPanel;
        add(myPanel);
        controller= c;
        /// //////////////////////////
        JMenuBar menuBar= new JMenuBar();
        setJMenuBar(menuBar);
        JMenu menu= new JMenu("action");
        JMenuItem  draw = new JMenuItem("draw");
        JMenuItem move = new JMenuItem("move");
        menu.add(draw);
        menu.add(move);
        menuBar.add(menu);
        draw.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controller.setActionInterface(new ActionDraw());
            }
        });

        move.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controller.setActionInterface( new ActionMove());
            }
        });

        /// ///////////////////////////////
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);

    }
}