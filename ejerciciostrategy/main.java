package ejerciciostrategy;


import ejerciciostrategy.hechizo.*;
import ejerciciostrategy.personaje.*;

public class main {
    public static void main(String[] args) {
        Personaje harry = new HarryPotter();
        Personaje hermione = new HermioneGranger();
        Personaje ron = new RonWeasley();

        harry.display();
        hermione.display();
        ron.display();

        ron.setHechizo(new ExpectoPatronum());
        ron.display();

        harry.setHechizo(new OculusReparo());
        harry.display();

        hermione.setHechizo(new Expelliarmus());
        hermione.display();

        System.out.println("Presiona Enter para salir...");
        try {
            System.in.read();
        } catch (Exception e) {
        }
    }
}
