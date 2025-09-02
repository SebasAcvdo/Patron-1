package interfacesonido;

public class Mute implements QuackBehavior {
    @Override
    public void quackBehavior() {
        System.out.println("*silcence...*");
    }
}