package br.com.maria.motornarrativo.estado;

import br.com.maria.motornarrativo.personagem.Personagem;

public class Calmo implements EstadoPersonagem {

    @Override
    public void agir(Personagem personagem) {
        System.out.println(personagem.getNome() + " está calmo e observa a situação.");
    }
}
