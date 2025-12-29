package br.com.maria.motornarrativo.personagem;

import br.com.maria.motornarrativo.estrategia.EstrategiaReacao;
import br.com.maria.motornarrativo.estrategia.Fugir;
import br.com.maria.motornarrativo.estrategia.Observar;
import br.com.maria.motornarrativo.estado.Amedrontado;
import br.com.maria.motornarrativo.estado.EstadoPersonagem;
import br.com.maria.motornarrativo.evento.Evento;
import br.com.maria.motornarrativo.evento.ObservadorEvento;

public class Personagem implements ObservadorEvento {

    private String nome;
    private EstadoPersonagem estado;
    private EstrategiaReacao estrategia;

    public Personagem(String nome, EstadoPersonagem estadoInicial) {
        this.nome = nome;
        this.estado = estadoInicial;
    }

    // GETTERS

    public String getNome() {
        return nome;
    }

    // STATE

    public void mudarEstado(EstadoPersonagem novoEstado) {
        this.estado = novoEstado;
    }


    // STRATEGY

    public void definirEstrategia(EstrategiaReacao estrategia) {
        this.estrategia = estrategia;
    }


    // AÇÃO FINAL

    public void agir() {
        estado.agir(this);

        if (estrategia != null) {
            estrategia.reagir(this);
        }
    }


    // OBSERVER

    @Override
    public void reagir(Evento evento) {
        System.out.println(nome + " percebe o evento: " + evento.getDescricao());

        // Transição de estado + estratégia (didático e claro)
        if (evento.getDescricao().toLowerCase().contains("atac")) {
            mudarEstado(new Amedrontado());
            definirEstrategia(new Fugir());
        } else {
            definirEstrategia(new Observar());
        }

        agir();
    }
}
