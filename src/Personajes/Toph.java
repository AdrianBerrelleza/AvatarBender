package Personajes;

import Interfaces.IMaestroTierra;

public class Toph  extends MaestroUnElemento implements IMaestroTierra {
    public Toph() {
        super("Toph", "Tierra");
    }

    @Override
    public void controlarTierra() {
        ataque();
        System.out.println("Pum piedra");
    }

    @Override
    public void ataque() {
            System.out.println("🪨🪨🪨🪨");

    }
}
