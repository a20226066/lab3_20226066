public class Main {

    public static void main(String[] args){
        Club club = new Club();
        club.setNombre("Los Girasoles");
        club.setCantidad(5);
        club.setTipo("Deportivo");


        Presidente presidente = new Presidente();
        presidente.setNombre("Ale");
        presidente.setCodigo("20226066");
        club.setPresidente(presidente);


        Evento evento = new Evento();
        evento.setNombre("compartir");
        evento.setFecha("Agosto");
        evento.setCantidad(50);

        System.out.println("El club" + club.getNombre() + "es de tipo" + club.getTipo() + "como presidente" + presidente.getNombre());
        System.out.println()

    }



}


