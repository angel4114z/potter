package ejerciciostrategy.personaje;

import ejerciciostrategy.hechizo.*;

public class HermioneGranger extends Personaje {
    public HermioneGranger(){
        this.hechizo = new WingardiumLeviosa();
    }

    @Override
    public void display() {
        System.out.println("Este es Hermione Granger");
        hechizo.lanzarHechizo();
    }
}
