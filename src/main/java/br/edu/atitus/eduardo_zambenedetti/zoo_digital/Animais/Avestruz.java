package br.edu.atitus.eduardo_zambenedetti.zoo_digital.Animais;

import br.edu.atitus.eduardo_zambenedetti.zoo_digital.especies.Ave;
import br.edu.atitus.eduardo_zambenedetti.zoo_digital.comportamentos.Corrida;

public class Avestruz extends Ave implements Corrida {
    public Avestruz(String nome, int idade) { super(nome, idade); }

    @Override
    public void emitirSom() { System.out.println(getNome() + " faz um som de eco abafado."); }

    @Override
    public void comer() { System.out.println(getNome() + " está comendo sementes e folhas do chão."); }

    @Override
    public void correr() { System.out.println(getNome() + " está correndo a passos largos na terra."); }
}