package oop.ocp;

public class Circle extends Shape{
    private double radius;
    public double getRadius(){
        return radius;
    }
    public void setRadius(double radius){
        if(radius>0) {
            this.radius = radius;
        } else if (radius<=0) {
            System.out.println("Invalid radius. Default value is 1 ");
            this.radius=1;
        }
    }
    public Circle(double radius){
        setRadius(radius);
    }
    @Override
    public double calculateArea(){
        return Math.PI*Math.pow(this.radius,2);
    }
}
