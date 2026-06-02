package br.edu.atitus.eduardo_zambenedetti.zoo_digital.Animais;

import br.edu.atitus.eduardo_zambenedetti.zoo_digital.especies.Peixe;
import br.edu.atitus.eduardo_zambenedetti.zoo_digital.comportamentos.Nado;

public class Salmao extends Peixe implements Nado {
    public Salmao(String nome, int idade) { super(nome, idade); }

    @Override public void emitirSom() { System.out.println("Splash da água saltando."); }
    @Override public void comer() { System.out.println(getNome() + " está comendo plâncton."); }
    @Override public void nadar() { System.out.println(getNome() + " nada contra a correnteza do rio."); }
}