package interfacesvolar;

public class FlyRocketPowered implements FlyBehavior {
    @Override
    public void flyBehavior() {
        System.out.println("I can fly with rockets!");
    }
}