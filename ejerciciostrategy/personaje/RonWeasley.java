package ejerciciostrategy.personaje;

import ejerciciostrategy.hechizo.*;

public class RonWeasley extends Personaje {
    public RonWeasley(){
        this.hechizo = new Expelliarmus();
    }

    @Override
    public void display() {
        System.out.println("Este es Ron Weasley");
        hechizo.lanzarHechizo();
    }
    
}
