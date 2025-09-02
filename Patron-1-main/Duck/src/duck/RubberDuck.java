package duck;

public class RubberDuck extends Duck {
    public RubberDuck() {
        quackBehavior = new interfacesonido.Squeak();
        flyBehavior = new interfacesvolar.FlyNoWay();
    }

    @Override
    public void display() {
        System.out.println("I'm a Rubber Duck");
    }
    
}