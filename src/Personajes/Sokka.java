package Personajes;

import Interfaces.IEstratega;
import Interfaces.IMaestroAgua;

public class Sokka extends Personaje implements IEstratega {

    private boolean boomerang;

    public Sokka() {
        super("Sokka", "Agua", "triste");
        boomerang = true;
    }

    public void setBoomerang(boolean boomerang) {
        this.boomerang = boomerang;
    }
    public boolean getBoomerang() {
        return boomerang;
    }

    public String toString() {
        return "Soy " + nombre + " de la nacion de " + nacion + " y estoy " + estadoAnimo;
    }

    @Override
    public void planerarBatalla() {
        System.out.println("Pensar... Pensar... IDEA");
    }
}
