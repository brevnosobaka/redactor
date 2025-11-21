package org.example.model;

import java.awt.geom.Point2D;
import java.awt.geom.RectangularShape;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import java.util.Collection;

public class Model {

    private MyShape etalon;
    private MyShape currentShape;
    private Collection<MyShape> list;

    public Model(MyShape s) {
        etalon = s;
        list  = new ArrayList<>();
    }
//    public void setStartPoint() {
//       currentShape = (MyShape) etalon.clone();
//       list.add(currentShape);
//    }
//
//    public void setEndPoint(Point2D []p) {
//        currentShape.setFrame(p);
//    }
//
    ////    public RectangularShape getShape() {
    ////        return shape;
    ////    }

    public Collection<MyShape> getList() {
        return list;
    }

    public void createCurrentShape(MyShape shape) {
        currentShape = shape;
        list.add(currentShape);
    }


//    public boolean hasShape() {
//        return startPoint != null && endPoint != null &&
//                !startPoint.equals(endPoint);
//    }
}
