package oop.ocp;
public class Main {
    public static void main(String[] args) {
        Shape rec=new Rectangle(5,10);
        System.out.printf("Area of rectangular is: %.2f%n ",rec.calculateArea());
        Shape wrongRec=new Rectangle(-10,0);
        System.out.printf("Area of rectangular is: %.2f%n ",wrongRec.calculateArea());
        Shape cir=new Circle(8);
        System.out.printf("Area of circle is: %.2f%n ",cir.calculateArea());
        Shape wrongCir=new Circle(-6);
        System.out.printf("Area of circle is: %.2f%n ",wrongCir.calculateArea());
        Shape ellipse=new Ellipse(9,8);
        System.out.printf("Area of ellipse is: %.2f%n ",ellipse.calculateArea());
        Shape wrongEllipse=new Ellipse(0,-50);
        System.out.printf("Area of ellipse is: %.2f%n ",wrongEllipse.calculateArea());
    }
}