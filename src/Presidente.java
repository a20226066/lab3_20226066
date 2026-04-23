public class Presidente {
    //nombre, codigo
    private String nombre;
    private String codigo;

    public String getNombre(){
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public String getCodigo(){
        return codigo;
    }
    public void setCodigo(String codigo){
        this.codigo = codigo;
    }

    public void edad(){
        System.out.println("La edad del presidente es de 20 años");

    }

}
