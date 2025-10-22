package ar.edu.unahur.obj2;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TecladoTest {
    private Jugador jugador= new Jugador();
    private Teclado teclado=new Teclado(jugador);



    @BeforeEach
    void setupJuego(){
        jugador.reset();
    }

    @Test
    void alTocarLetraDElPersonajeAvanza() {

        teclado.moverAlPersonaje('d');
        assertEquals(1, jugador.getPosX());
        assertEquals(1, jugador.getCantMovimientos());

    }


    @Test
    void dadoUnPersonajeSiAvanzaYRetrocedeLoHaceCorrectamente() {

        teclado.moverAlPersonaje('d');
        teclado.moverAlPersonaje('d');
        teclado.moverAlPersonaje('a');
        assertEquals(1, jugador.getPosX());
        assertEquals(3, jugador.getCantMovimientos());

    }


    @Test
    void alTocarCPersonajeAvanzaYMueveCorrectamente() {

        teclado.moverAlPersonaje('c');
        assertEquals(3, jugador.getPosX());
        assertEquals(1, jugador.getCantMovimientos());



    }

    @Test
    void alTocarAPersonajeRetrocedeCorrectamente() {

        teclado.moverAlPersonaje('a');
        assertEquals(-1, jugador.getPosX());
        assertEquals(1, jugador.getCantMovimientos());

    }

     @Test
    void alTocarsPersonajeBajaCorrectamente() {

        teclado.moverAlPersonaje('s');
        assertEquals(-1, jugador.getPosY());
        assertEquals(1, jugador.getCantMovimientos());

    }

     @Test
    void alTocarWPersonajeSubeCorrectamente() {

        teclado.moverAlPersonaje('w');
        assertEquals(1, jugador.getPosY());
        assertEquals(1, jugador.getCantMovimientos());

    }









}
