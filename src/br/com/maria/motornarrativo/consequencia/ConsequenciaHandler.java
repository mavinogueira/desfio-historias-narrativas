package br.com.maria.motornarrativo.consequencia;

import br.com.maria.motornarrativo.evento.Evento;

public abstract class ConsequenciaHandler {

    protected ConsequenciaHandler proximo;

    public void setProximo(ConsequenciaHandler proximo) {
        this.proximo = proximo;
    }

    public void processar(Evento evento) {
        executar(evento);
        if (proximo != null) {
            proximo.processar(evento);
        }
    }

    protected abstract void executar(Evento evento);
}
