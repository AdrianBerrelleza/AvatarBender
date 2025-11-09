package Personajes;

import Interfaces.IMaestroFuego;
import Interfaces.ISabio;

public class Iroh extends MaestroUnElemento implements ISabio, IMaestroFuego {
    public Iroh() {
        super("Iroh", "Fuego");
    }

    @Override
    public void controlarFuego() {
        ataque();
        System.out.println("No se porten mal chavos 🤙");
    }

    @Override
    public void darConsejoFilosofico() {
        System.out.println("No se");
    }

    @Override
    public void ataque() {
        System.out.println("🔥🔥🍵🍵");
    }
}
