package br.com.maria.motornarrativo.consequencia;

import br.com.maria.motornarrativo.evento.Evento;

public class ImpactoEmocional extends ConsequenciaHandler{

    @Override
    protected void executar(Evento evento) {
        System.out.println("Consequência emocional gerada pelo evento.");
    }
}
