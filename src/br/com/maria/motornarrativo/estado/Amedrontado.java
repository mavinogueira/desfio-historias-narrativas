package br.com.maria.motornarrativo.estado;

import br.com.maria.motornarrativo.personagem.Personagem;

public class Amedrontado implements EstadoPersonagem {

    @Override
    public void agir(Personagem personagem) {
        System.out.println(personagem.getNome() + " está com medo e tenta fugir!");
    }
}
