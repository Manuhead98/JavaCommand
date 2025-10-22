package ar.edu.unahur.obj2;

public class Bajar extends MovimientoCommand {

    public Bajar(Jugador jugador) {
        super(jugador);
        //TODO Auto-generated constructor stub
    }

    @Override
    public void doMovete() {
       jugador.bajar();
    }

}
