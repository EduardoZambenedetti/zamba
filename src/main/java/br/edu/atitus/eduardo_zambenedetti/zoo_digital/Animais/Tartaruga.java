package br.edu.atitus.eduardo_zambenedetti.zoo_digital.Animais;

import br.edu.atitus.eduardo_zambenedetti.zoo_digital.comportamentos.Nado;
import br.edu.atitus.eduardo_zambenedetti.zoo_digital.especies.Reptil;

import br.edu.atitus.eduardo_zambenedetti.zoo_digital.comportamentos.Corrida;

public class Tartaruga extends Reptil implements Nado, Corrida {
    public Tartaruga(String nome, int idade) { super(nome, idade); }

    @Override public void emitirSom() { System.out.println("Grunhido abafado."); }
    @Override public void comer() { System.out.println(getNome() + " está comendo folhas e algas."); }
    @Override public void nadar() { System.out.println(getNome() + " nada graciosamente com suas nadadeiras."); }
    @Override public void correr() { System.out.println(getNome() + " anda bem devagar na areia da praia."); }
}