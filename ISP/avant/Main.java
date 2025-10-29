package ISP.avant;

public class Main {
    public static void main(String[] args) {
        Worker human = new HumanWorker();
        human.work();
        human.eat();

        System.out.println();

        
        Worker robot = new RobotWorker();
        robot.work();
        try {
            robot.eat();  
        } catch (UnsupportedOperationException e) {
            System.out.println("Exception : " + e.getMessage()+"!");
        }
    }

}
