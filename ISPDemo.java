/*
Q5. Refactor large Worker interface into smaller interfaces:
   - Workable, Feedable, Restable, Payable
   - HumanWorker implements all
   - RobotWorker implements only Workable & Payable

👉 Description:
   ISP states that no class should be forced to implement interfaces it doesn't use.
*/

interface Workable { void work(); }
interface Feedable { void eat(); }
interface Restable { void sleep(); }
interface Payable { void getPaid(); }

class HumanWorker implements Workable, Feedable, Restable, Payable {
    public void work() { System.out.println("Human working..."); }
    public void eat() { System.out.println("Human eating..."); }
    public void sleep() { System.out.println("Human sleeping..."); }
    public void getPaid() { System.out.println("Human getting paid."); }
}

class RobotWorker implements Workable, Payable {
    public void work() { System.out.println("Robot assembling parts..."); }
    public void getPaid() { System.out.println("Robot maintained by service cost."); }
}

public class ISPDemo {
    public static void main(String[] args) {
        Workable human = new HumanWorker();
        Workable robot = new RobotWorker();
        human.work();
        robot.work();


        HumanWorker human1 = new HumanWorker();
        RobotWorker robot1 = new RobotWorker();

        human1.work();
        human1.getPaid();
        human1.eat();
        human1.sleep();

        System.out.println("--------------------");

        robot1.work();
        robot1.getPaid();
    }
}
