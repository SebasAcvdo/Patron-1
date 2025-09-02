package duck;
import interfacesvolar.FlyBehavior;
import interfacesonido.QuackBehavior;
public abstract class Duck {

    // comportamientos 
    public FlyBehavior flyBehavior;
    public QuackBehavior quackBehavior;

    public Duck(){}


    public abstract void display();

    public void performFly(){
        flyBehavior.flyBehavior();
    }

    public void performQuack(){
        quackBehavior.quackBehavior();
    }

    public void setFlyBehavior(FlyBehavior fb) {
        flyBehavior = fb;
    }

    public void setQuackBehavior(QuackBehavior qb) {
        quackBehavior = qb;
    }
    public void swim(){
        System.out.println("All duck float, even decoys!");
    }

}

