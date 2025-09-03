package oop.ocp;

public class Rectangle extends Shape{
    private double  width, height;

    public double getWidth() {
        return  width;
    }

    public void setWidth(double  width) {
        //validation
        if(width>0) {
            this.width = width;
        }else if(width<=0){
            System.out.println("Invalid width. Default value is 1 ");
            this.width=1;
        }
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        //validation
        if(height>0) {
            this.height = height;
        }
        else if(height<=0){
            System.out.println("Invalid height. Default value is 1 ");
            this.height=1;
        }
    }
    public Rectangle(double width,double height){
        //constructor better than assign them  directly bc have setter
        //do not use this.height=height --> has no validation
        setWidth(width);
        setHeight(height);
    }
    @Override
    public double calculateArea(){
        return this.width*this.height;
    }
}
