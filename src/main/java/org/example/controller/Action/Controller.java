package org.example.controller;

import org.example.controller.Action.ActionDraw;
import org.example.controller.Action.ActionInterface;
import org.example.model.Model;
import org.example.model.MyShape;
import org.example.view.MyFrame;
import org.example.view.MyPanel;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Point2D;
import java.util.Collection;

public class Controller {
    private Model model;
    private MyPanel view;
    MyFrame frame ;
    Point2D[] p;
    ActionInterface actionInterface;
    //private boolean isDrawing = false;

    public Controller() {
        this.model = new Model(new MyShape(new Ellipse2D.Double()));
        this.view = new MyPanel();
        view.setController(this);

        frame = new MyFrame(view,this);
        actionInterface = new ActionDraw(model,new MyShape(new Ellipse2D.Double()));
    }

    public Model getModel() {
        return model;
    }

    public void setActionInterface(ActionInterface actionInterface) {
        this.actionInterface = actionInterface;
        actionInterface.setModel(model);
        actionInterface.setSampleShape(new MyShape(new Ellipse2D.Double()));
    }

    //    public void setRectangleMode() {
//        model.setCurrentShapeType(Model.ShapeType.RECTANGLE);
//        System.out.println("Квадрат");
//        view.repaint();
//    }
//
//    public void setEllipseMode() {
//        model.setCurrentShapeType(Model.ShapeType.ELLIPSE);
//        System.out.println("Круг");
//        view.repaint();
//    }
    public Collection<MyShape> translate(){
        return model.getList();
    }

    public void mousePressed(Point point) {
        actionInterface.mousePressed(point);
    }

    public void mouseDragged(Point point) {
        actionInterface.mouseDragged(point);
    }
}