import Personajes.Aang;
import Personajes.Katara;
import Personajes.Personaje;
import Personajes.Sokka;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Sokka sokka = new Sokka();
        sokka.presentacion();
        System.out.println(sokka);

        Personaje personaje = new Sokka();
        personaje.presentacion();

        Katara katara = new Katara();
        katara.presentacion();
        katara.controlarAgua();

        Aang ang = new Aang();
        ang.presentacion();
        ang.controlarAgua();
        ang.controlarAire();
        ang.controlarTierra();
        ang.controlarFuego();


    }
}