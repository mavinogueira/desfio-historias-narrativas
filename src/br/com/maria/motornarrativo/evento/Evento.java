package br.com.maria.motornarrativo.evento;

public class Evento {

    private final String descricao;

    public Evento(String descricao) {
        this.descricao = descricao;

    }

    public String getDescricao() {
        return descricao;
    }
}
