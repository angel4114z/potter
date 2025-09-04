package ejerciciostrategy.personaje;

import ejerciciostrategy.hechizo.*;

public class HarryPotter extends Personaje {
    public HarryPotter(){
        this.hechizo = new ExpectoPatronum();
    }

    @Override
    public void display() {
        System.out.println("Este es Harry Potter");
        hechizo.lanzarHechizo();
    }
    
}
