import java.util.ArrayList;

public class Club {
    //nombre, cantidad miembros, presidente, tipo club
    private String nombre;
    private int cantidad;
    private Presidente presidente;
    private String tipo;
    private ArrayList<Evento> eventos;

    public String getNombre(){
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public int getCantidad(){
        return cantidad;
    }
    public void setCantidad(int cantidad){
        this.cantidad = cantidad;
    }

    public Presidente getPresidente(){
        return presidente;
    }
    public void setPresidente(Presidente presidente){
        this.presidente = presidente;
    }

    public String getTipo(){
        return tipo;
    }
    public void setTipo(String tipo){
        this.tipo = tipo;
    }

    public void tiempo(){
        System.out.println("El tiempo de apertura del club es de 5 años");
    }


}
