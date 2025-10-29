package OCP.avant;

public class AreaCalculator {
    public double CalculatorArea(Object shape) {
        if(shape instanceof Rectangle){
            Rectangle rectangle = (Rectangle)shape;
            return rectangle.getWitdh()*rectangle.getHeight();
        } else if (shape instanceof Circle){
            Circle circle= (Circle)shape;
            return Math.PI* circle.getRaduis();
        }
        throw new IllegalArgumentException("Unkwon shape");
    }
}
