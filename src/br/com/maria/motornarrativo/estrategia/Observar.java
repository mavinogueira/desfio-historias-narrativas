package br.com.maria.motornarrativo.estrategia;

import br.com.maria.motornarrativo.personagem.Personagem;

public class Observar implements EstrategiaReacao{

    @Override
    public void reagir(Personagem personagem) {
        System.out.println(personagem.getNome() + " observa atentamente o que acontece.");
    }
}
