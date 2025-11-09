package Personajes;

import Interfaces.IMaestroFuego;

public class Zuko extends MaestroUnElemento implements IMaestroFuego {
    public Zuko() {
        super("Zuko",  "Fuego");
    }

    @Override
    public void controlarFuego() {
        ataque();
        System.out.println("Mi papá no me quiere");

    }

    @Override
    public void ataque() {
        System.out.println("🔥🔥🔥🔥🔥");
    }
}
