package br.com.maria.motornarrativo.narrativa;

import br.com.maria.motornarrativo.consequencia.ConsequenciaHandler;
import br.com.maria.motornarrativo.evento.Evento;

public class MotorNarrativo {

    private ConsequenciaHandler cadeiaConsequencias;

    public MotorNarrativo(ConsequenciaHandler cadeiaConsequencias) {
        this.cadeiaConsequencias = cadeiaConsequencias;
    }

    public void processarEvento(Evento evento) {
        System.out.println("Motor narrativo processando evento...");
        cadeiaConsequencias.processar(evento);
    }
}
