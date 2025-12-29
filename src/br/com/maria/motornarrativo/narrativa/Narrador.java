package br.com.maria.motornarrativo.narrativa;

import br.com.maria.motornarrativo.evento.Evento;
import br.com.maria.motornarrativo.evento.ObservadorEvento;

public class Narrador implements ObservadorEvento {

    @Override
    public void reagir(Evento evento) {
        System.out.println("Narrador registra o evento: " + evento.getDescricao());
    }
}
