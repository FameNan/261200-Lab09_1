package oop.ocp;

public class AreaCalculator {
    public double calculateArea(Shape shape){
        //TODO
       return shape.calculateArea(); //OCP
    }
}
//AreaCalculator class follows OCP we can add new shapes without modifying this class at all
