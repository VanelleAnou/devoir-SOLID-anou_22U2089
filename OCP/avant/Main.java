package OCP.avant;

public class Main {
    public static void main(String[] args) {
        AreaCalculator calculator = new AreaCalculator();

        Rectangle rectangle = new Rectangle(5, 10);
        Circle circle = new Circle(7);

        System.out.println("Area Rectangle: " + calculator.CalculatorArea(rectangle));
        System.out.println("Area Circle: " + calculator.CalculatorArea(circle));
    }

}
