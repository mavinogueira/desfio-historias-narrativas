package br.com.maria.motornarrativo.evento;

import java.util.ArrayList;
import java.util.List;

public class GerenciadorEventos {

    private final List<ObservadorEvento> observadores = new ArrayList<>();


    public void registrar(ObservadorEvento observador) {
        observadores.add(observador);
    }

    public void notificar(Evento evento) {
        for (ObservadorEvento obs : observadores) {
            obs.reagir(evento);
        }
    }
}
