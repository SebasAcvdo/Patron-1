package interfacesonido;

public class Squeak implements QuackBehavior {
    @Override
    public void quackBehavior() {
        System.out.println("Squeak");
    }
}
