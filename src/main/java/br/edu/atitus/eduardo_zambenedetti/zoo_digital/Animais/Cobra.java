package br.edu.atitus.eduardo_zambenedetti.zoo_digital.Animais;

import br.edu.atitus.eduardo_zambenedetti.zoo_digital.especies.Reptil;
import br.edu.atitus.eduardo_zambenedetti.zoo_digital.comportamentos.Corrida; // Usado para locomoção terrestre rápida
import br.edu.atitus.eduardo_zambenedetti.zoo_digital.comportamentos.Predacao;

public class Cobra extends Reptil implements Corrida, Predacao {
    public Cobra(String nome, int idade) { super(nome, idade); }

    @Override public void emitirSom() { System.out.println("Sssssss (sibilo)."); }
    @Override public void comer() { System.out.println(getNome() + " engole a presa inteira."); }
    @Override public void correr() { System.out.println(getNome() + " rasteja velozmente pelo solo."); }
    @Override public void cacar() { System.out.println(getNome() + " está caçando roedores usando o bote."); }
}