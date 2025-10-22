package ar.edu.unahur.obj2;

import java.util.ArrayList;
import java.util.List;

public class Correr extends MovimientoCommand {
    List<MovimientoCommand> movimientos= new ArrayList<>();

    public Correr(Jugador jugador, Integer cantPasos) {
        super(jugador);
        for (Integer i =0; i < cantPasos; i++){
            movimientos.add(new Avanzar(jugador));
        }
        
    }

    @Override
    public void doMovete() {
        movimientos.forEach(MovimientoCommand::doMovete);
    }

}
