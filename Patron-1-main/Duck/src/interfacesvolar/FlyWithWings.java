package interfacesvolar;

public class FlyWithWings implements FlyBehavior{
    @Override
    public void flyBehavior() {
        System.out.println("I can fly with my Wings");
    }
}