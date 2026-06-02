package br.edu.atitus.eduardo_zambenedetti.zoo_digital.Animais;

import br.edu.atitus.eduardo_zambenedetti.zoo_digital.especies.Ave;
import br.edu.atitus.eduardo_zambenedetti.zoo_digital.comportamentos.Voo;
import br.edu.atitus.eduardo_zambenedetti.zoo_digital.comportamentos.Predacao;

public class Aguia extends Ave implements Voo, Predacao {
    public Aguia(String nome, int idade) { super(nome, idade); }

    @Override
    public void emitirSom() { System.out.println(getNome() + " grita agudamente no céu."); }

    @Override
    public void comer() { System.out.println(getNome() + " está se alimentando de sua presa."); }

    @Override
    public void voar() { System.out.println(getNome() + " está planando alto nas correntes de ar."); }

    @Override
    public void cacar() { System.out.println(getNome() + " mergulha em alta velocidade para caçar um roedor."); }
}