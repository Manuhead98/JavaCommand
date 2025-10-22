package ar.edu.unahur.obj2;

public class Subir extends MovimientoCommand {

    public Subir(Jugador jugador) {
        super(jugador);
        //TODO Auto-generated constructor stub
    }

    @Override
    public void doMovete() {
       jugador.subir();
    }

}
