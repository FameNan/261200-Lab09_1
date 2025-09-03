package oop.ocp;

public class Ellipse extends Shape {
    private double majorAxis,minorAxis;

    public void setMajorAxis(double majorAxis) {
        if(majorAxis>0) {
            this.majorAxis = majorAxis;
        }
        else {
            System.out.println("Invalid major axis. Default value is 1 ");
            this.majorAxis=1;
        }
    }
    public void setMinorAxis(double minorAxis) {
        if(minorAxis>0) {
            this.minorAxis = minorAxis;
        }
        else {
            System.out.println("Invalid minor axis. Default value is 1 ");
            this.minorAxis = 1;
        }
    }
    public Ellipse(double majorAxis,double minorAxis){
        setMajorAxis(majorAxis);
        setMinorAxis(minorAxis);
    }
    public double getMajorAxis() {
        return majorAxis;
    }
    public double getMinorAxis() {
        return minorAxis;
    }

    @Override
    public double calculateArea(){
        return Math.PI*this.majorAxis*this.minorAxis;
    }
}
//This is advance method for not calculate area in ellipse
/*public Ellipse(double majorAxis,double minorAxis){
    if(majorAxis<=0||minorAxis<=0){
        System.out.println("Invalid axis both. Default value is 1 ");
        this.majorAxis=1;
        this.minorAxis=1;
    }else if(majorAxis>=minorAxis){
        this.majorAxis=majorAxis;
        this.minorAxis=minorAxis;
    }else{
        this.majorAxis=minorAxis;
        this.minorAxis=majorAxis;
    }
}*/
