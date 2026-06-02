
package br.edu.atitus.eduardo_zambenedetti.zoo_digital.Animais;

import br.edu.atitus.eduardo_zambenedetti.zoo_digital.especies.Mamifero;
import br.edu.atitus.eduardo_zambenedetti.zoo_digital.comportamentos.Corrida;
import br.edu.atitus.eduardo_zambenedetti.zoo_digital.comportamentos.Predacao;

public class Leao extends Mamifero implements Corrida, Predacao {
    public Leao(String nome, int idade) { super(nome, idade); }

    @Override
    public void emitirSom() { System.out.println(getNome() + " ruge alto na savana!"); }

    @Override
    public void comer() { System.out.println(getNome() + " está devorando carne."); }

    @Override
    public void correr() { System.out.println(getNome() + " está correndo em alta velocidade."); }

    @Override
    public void cacar() { System.out.println(getNome() + " está caçando uma zebra com o bando."); }
}