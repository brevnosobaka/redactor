package org.example.model;

import java.awt.*;
import java.awt.geom.Point2D;
import java.awt.geom.RectangularShape;
import java.util.Collection;

public class MyShape {
    Color color;
    RectangularShape shape;
    FillBehavior fillBehavior= FillBehavior.NOFILL;

    public MyShape(RectangularShape shape) {
        this.shape = shape;
    }

    public MyShape(Color color, RectangularShape shape) {
        this.color = color;
        this.shape = shape;
    }

    public void setFillBehavior(FillBehavior fillBehavior) {
        this.fillBehavior = fillBehavior;
    }

    public Object clone(){
        MyShape s = new MyShape(color,(RectangularShape) shape.clone());
        s.fillBehavior=fillBehavior;
        return s;
    }
    public  void setFrame(Point2D[] p){
        shape.setFrameFromDiagonal(p[0],p[1]);
    }
    public void draw(Graphics2D g){
        Paint p = g.getPaint();
        g.setColor(color);
        fillBehavior.draw(g,shape);
        g.setPaint(p);
    }

    public RectangularShape getShape() {
        return shape;

    }
}
