package br.com.maria.motornarrativo.consequencia;

import br.com.maria.motornarrativo.evento.Evento;

public class ImpactoMundo extends ConsequenciaHandler{

    @Override
    protected void executar(Evento evento) {
        System.out.println("O mundo foi afetado pelo evento.");
    }
}
