package br.edu.atitus.eduardo_zambenedetti.zoo_digital.app; // Mesmo pacote do arquivo app.java

public class Main {

    public static void main(String[] args) {
        // Instancia a classe app (com a minúsculo, combinando com o seu arquivo)
        app meuApp = new app();

        // Executa o método responsável por rodar o menu CLI
        meuApp.executar();
    }

}