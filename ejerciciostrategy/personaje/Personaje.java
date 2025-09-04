package ejerciciostrategy.personaje;
import ejerciciostrategy.hechizo.*;

public class Personaje {
    Hechizo hechizo;
    public Personaje(){};

    public void usarHechizo(){
        hechizo.lanzarHechizo();
    }
    public void display(){ 
    }
    public void setHechizo(Hechizo h){
        this.hechizo = h;
    }

    
}
