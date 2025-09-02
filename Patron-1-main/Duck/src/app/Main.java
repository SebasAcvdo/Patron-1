package app;

import duck.*;                 // Importa todas las clases de duck
import interfacesvolar.*;      // Importa comportamientos de vuelo
import interfacesonido.*;      // Importa comportamientos de sonido

public class Main {
    public static void main(String[] args) {
        Duck mallard = new MallardDuck();
        mallard.display();
        mallard.performFly();
        mallard.performQuack();

        System.out.println("-----------");

        Duck rubber = new RubberDuck();
        rubber.display();
        rubber.performFly();
        rubber.performQuack();

        System.out.println("-----------");

        Duck decoy = new DecoyDuck();
        decoy.display();
        decoy.performFly();
        decoy.performQuack();

        System.out.println("-----------");

        decoy.setFlyBehavior(new FlyRocketPowered());
        decoy.setQuackBehavior(new Quack());

        decoy.display();
        decoy.performFly();   
        decoy.performQuack(); 
    }   

}
