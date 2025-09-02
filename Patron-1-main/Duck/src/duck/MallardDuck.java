package duck;

public class MallardDuck extends Duck {
    
    public MallardDuck(){
        quackBehavior = new interfacesonido.Quack();
        flyBehavior = new interfacesvolar.FlyWithWings();
    }

    @Override
    public void display() {
        System.out.println("I'm a real Mallard duck");
    }
    
}