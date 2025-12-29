package br.com.maria.motornarrativo.app;

import br.com.maria.motornarrativo.estado.Calmo;
import br.com.maria.motornarrativo.evento.Evento;
import br.com.maria.motornarrativo.evento.GerenciadorEventos;
import br.com.maria.motornarrativo.personagem.Personagem;

public class Main {
    public static void main(String[] args) {

        GerenciadorEventos gerenciador = new GerenciadorEventos();

        // personagem começa calmo
        Personagem fulana = new Personagem("Fulana", new Calmo());

        // registra o personagem como observador
        gerenciador.registrar(fulana);

        // dispara o evento
        gerenciador.notificar(new Evento("Fulano surge novamente"));
    }
}
