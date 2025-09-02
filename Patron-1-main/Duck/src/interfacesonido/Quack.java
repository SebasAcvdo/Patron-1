package interfacesonido;

public class Quack implements QuackBehavior {
    @Override
    public void quackBehavior() {
        System.out.println("Quack");
    }
}