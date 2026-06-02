package br.edu.atitus.eduardo_zambenedetti.zoo_digital.Animais;

import br.edu.atitus.eduardo_zambenedetti.zoo_digital.especies.Mamifero;
import br.edu.atitus.eduardo_zambenedetti.zoo_digital.comportamentos.Voo;
import br.edu.atitus.eduardo_zambenedetti.zoo_digital.comportamentos.Predacao;

public class Morcego extends Mamifero implements Voo, Predacao {
    public Morcego(String nome, int idade) { super(nome, idade); }

    @Override
    public void emitirSom() { System.out.println(getNome() + " emite ultrassom para ecolocalização."); }

    @Override
    public void comer() { System.out.println(getNome() + " está comendo frutas e insetos."); }

    @Override
    public void voar() { System.out.println(getNome() + " está voando em zigue-zague na escuridão."); }

    @Override
    public void cacar() { System.out.println(getNome() + " está caçando mariposas durante o voo."); }
}