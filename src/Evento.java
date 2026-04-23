public class Evento {
    //nombre,fecha,cantidad
    private String nombre;
    private String fecha;
    private int cantidad;

    public String getNombre(){
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public String getFecha(){
        return fecha;
    }
    public void setFecha(String fecha){
        this.fecha = fecha;
    }

    public int getCantidad(){
        return cantidad;
    }
    public void setCantidad(int cantidad){
        this.cantidad = cantidad;
    }

    public void lugar(){
        System.out.println("El lugar del evento sera en la universidad PUCP");
    }
}
