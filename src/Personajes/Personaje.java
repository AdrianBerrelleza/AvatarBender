package Personajes;

public class Personaje {
    protected String nombre;
    protected String nacion;
    protected String estadoAnimo;

    public Personaje(String nombre, String nacion) {
        this.nombre = nombre;
        this.nacion = nacion;
        estadoAnimo = "Feliz";
    }
    public Personaje(String nombre, String nacion, String estadoAnimo) {
        this.nombre = nombre;
        this.nacion = nacion;
        this.estadoAnimo = estadoAnimo;
    }
    public Personaje(){
        nacion = "Tierra";
        nombre = "Suki";
        estadoAnimo = "Enojona";
    }

    //region GETTERS Y SETTERS
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getNacion() {
        return nacion;
    }
    public void setNacion(String nacion) {
        this.nacion = nacion;
    }
    public String getEstadoAnimo() {
        return estadoAnimo;
    }
    public void setEstadoAnimo(String estadoAnimo) {
        this.estadoAnimo = estadoAnimo;
    }
    //endregion

    public void presentacion(){
        System.out.println("Hola soy " + nombre + " de la nacion " + nacion);
    }

    public String toString(){
        return nombre + " : " + nacion + "\nAnimo: " + estadoAnimo;
    }
}
