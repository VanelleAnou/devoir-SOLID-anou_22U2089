package OCP.apres;

public class Rectangle implements Shape{
    private double width;
    private double heigth;
    public Rectangle(double width,double height){
        this.width=width;
        this.heigth=height;
    }
    @Override
    public double calculateArea(){
        return width * heigth;
    }

}
