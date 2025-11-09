import Interfaces.*;
import Personajes.*;

import java.util.ArrayList;

public class ReunionEquipoAvatar {

    public static void main(String[] args) {
        ArrayList<Personaje> equipoAvatar= new ArrayList<>();

        equipoAvatar.add(new Aang());
        equipoAvatar.add(new Katara());
        equipoAvatar.add(new Sokka());
        equipoAvatar.add(new Zuko());
        equipoAvatar.add(new Toph());
        equipoAvatar.add(new Iroh());

        for (Personaje p : equipoAvatar) {
            System.out.println("=============================");
            p.presentacion();

            if(p instanceof IEstratega) {
                ((IEstratega) p).planerarBatalla();
            }
            if(p instanceof ISabio) {
                ((ISabio) p).darConsejoFilosofico();
            }
            if(p instanceof IMaestroAgua) {
                ((IMaestroAgua) p).controlarAgua();
            }
            if(p instanceof IMaestroAire) {
                ((IMaestroAire) p).controlarAire();
            }
            if(p instanceof IMaestroFuego) {
                ((IMaestroFuego) p).controlarFuego();
            }
            if(p instanceof IMaestroTierra) {
                ((IMaestroTierra) p).controlarTierra();
            }
        }

    }

}

/*
* 1. Polimorfismo: ¿Por qué fue posible añadir objetos de tipos tan diferentes
* (Aang, Sokka, Iroh) a la misma lista ArrayList<Personaje>?
*
* - Cada una de las clases de los personajes heredan directamente o indirectamente
*   de la clase personaje
*
* 2. instanceof y Casting: En la Parte 2, ¿por qué fue necesario usar instanceof
* antes de llamar a planearBatalla()? ¿Qué error habría ocurrido si intentaras
* llamar p.planearBatalla() directamente en la variable p (que es de tipo Personaje)?
*
* - Se usa instanceof para verificar que el objeto implementa la interfaz adecuada
*
* - Error de compilacion
*
* 3. Diseño de Iroh: ¿Qué dos "tipos" (o contratos) combina la clase Iroh?
* ¿Cómo demuestra esto la flexibilidad de las interfaces sobre la herencia?
*
* - ISabio y IMaestroFuego
*
* - A diferencia de la herencia, es posible implementar varias interfaces
* */


