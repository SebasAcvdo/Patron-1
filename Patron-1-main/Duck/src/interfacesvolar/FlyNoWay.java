package interfacesvolar;

public class FlyNoWay implements FlyBehavior {
    @Override
    public void flyBehavior() {
        System.out.println("I can't fly");
    }
}
