package duck;
import InterfacesVolar.FlyBehavior;
import InterfacesSonido.QuackBehavior;
public abstract class Duck {

    // comportamientos 
    private FlyBehavior flyBehavior;
    private QuackBehavior quackBehavior;

    public Duck(){}


    public abstract void display();

    public void performFly(){
        flyBehavior.flyBehavior();
    }

    public void performQuack(){
        quackBehavior.quackBehavior();

    public void swim(){
        System.out.println("All duck float, even decoys!");
    }

}

