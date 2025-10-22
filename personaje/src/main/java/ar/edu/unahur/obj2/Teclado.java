package ar.edu.unahur.obj2;

import java.util.HashMap;

public class Teclado {
    private HashMap<Character,MovimientoCommand> keyCommand = new HashMap<>();

    
    
    public Teclado(Jugador jugador) {
        keyCommand.put('w',new Subir(jugador));
        keyCommand.put('a',new Retroceder(jugador));
        keyCommand.put('s',new Bajar(jugador));
        keyCommand.put('d',new Avanzar(jugador));
        keyCommand.put('c',new Correr(jugador,3));
    }

    public void moverAlPersonaje(Character letra){
        keyCommand.get(letra).movete();
    };
    
}
