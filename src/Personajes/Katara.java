package Personajes;

import Interfaces.IMaestroAgua;
import Interfaces.IMaestroFuego;

public class Katara extends MaestroUnElemento implements IMaestroAgua {

    public Katara() {
        super("Katara", "Agua");
    }

    @Override
    public void controlarAgua() {
        ataque();
        System.out.println("AAAAAHHHH!!");

    }

    @Override
    public void ataque() {
        System.out.println("💧🌊🌊🌊💧");
    }
}
