package Personajes;

import Interfaces.IMaestroAgua;
import Interfaces.IMaestroAire;
import Interfaces.IMaestroFuego;
import Interfaces.IMaestroTierra;

public class Aang extends Personaje implements IMaestroAgua, IMaestroAire, IMaestroTierra, IMaestroFuego {

    private Boolean estadoAvatar;

    public Aang() {
        super("Aang", "Aire", "Feliz");
        estadoAvatar = true;
    }
    @Override
    public void controlarAgua() {
        if(estadoAvatar) {
            System.out.println("🌊🌊🌊🌊🌊");
        }else{
            System.out.println("💧💧💧💧💧");
        }

    }

    @Override
    public void controlarAire() {
        if(estadoAvatar) {
            System.out.println("🌪️🌪️🌪️🌪️");
        }else{
            System.out.println("💨🍃🍃🍃");
        }
    }

    @Override
    public void controlarFuego() {
        if(estadoAvatar) {
            System.out.println("🔥🔥🔥🔥");
        }else{
            System.out.println("🕯️🕯️🕯️🕯️");
        }

    }

    @Override
    public void controlarTierra() {
        if(estadoAvatar) {
            System.out.println("️⛰️⛰️🏔️🗻");
        }else{
            System.out.println("🪨🪨🪨🪨🪨️");
        }
    }
}
