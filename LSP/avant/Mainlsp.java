package LSP.avant;

public class Mainlsp {
    public static void main(String[] args) {
        Rectangle rectangle= new Rectangle();
        rectangle.setWidth(5);
        rectangle.setHeigth(4);
        System.out.println("Aire du rectangle="+rectangle.getArea());

        Rectangle rectangle1=new Square();
        rectangle1.setWidth(5);
        rectangle1.setHeigth(4);
        System.out.println("Aire du carré="+rectangle1.getArea());
    }

}
