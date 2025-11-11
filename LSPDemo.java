/*
Q9. Refactor Bird and Penguin to follow LSP.

👉 Description:
   Instead of forcing all birds to fly, we create separate behaviors for flying and non-flying animals.
*/

interface Flyable {
    void fly();
}

class Bird {
    public void eat() { System.out.println("Bird eating..."); }
}

class Sparrow extends Bird implements Flyable {
    public void fly() { System.out.println("Sparrow flying high."); }
}

class Penguin extends Bird {
    public void swim() { System.out.println("Penguin swimming."); }
}

public class LSPDemo {
    public static void main(String[] args) {
        Bird b = new Sparrow();
        Bird p = new Penguin();
        ((Flyable)b).fly();
        ((Penguin)p).swim();
    }
}
