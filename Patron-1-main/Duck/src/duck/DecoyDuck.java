package duck;
public class DecoyDuck extends Duck{
    
    public DecoyDuck(){
        quackBehavior = new interfacesonido.Mute();
        flyBehavior = new interfacesvolar.FlyNoWay();
    }
    
    @Override
    public void display() {
        System.out.println("I'm a decoy duck");
    }

}