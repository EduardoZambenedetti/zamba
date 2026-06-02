package br.edu.atitus.eduardo_zambenedetti.zoo_digital.app; // Atualizado para corresponder à pasta que tem atualmente

import br.edu.atitus.eduardo_zambenedetti.zoo_digital.especies.Animal;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


// Lembre-se de importar os seus animais e comportamentos se estiverem noutros pacotes
// import animais.*;
// import comportamentos.*;
// import especies.Animal;

public class ZooDigitalApp {

    // O método MAIN está aqui dentro, exatamente como o professor pediu!
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Mantém a lista de animais persistente
        List<Animal> animais = new ArrayList<>();
        int opcao = 0;

        System.out.println("=====================================");
        System.out.println("     BEM-VINDO AO ZOO DIGITAL!       ");
        System.out.println("=====================================");

        // Permanece em execução até que o utilizador escolha sair
        while (opcao != 8) {
            System.out.println("\n--- MENU DE OPÇÕES ---");
            System.out.println("1. Cadastrar Animal");
            System.out.println("2. Listar Todos Animais");
            System.out.println("3. Listar Animais Corredores");
            System.out.println("4. Listar Animais Nadadores");
            System.out.println("5. Listar Animais Voadores");
            System.out.println("6. Listar Animais Predadores");
            System.out.println("7. Exibir Total de Animais");
            System.out.println("8. Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());

                switch (opcao) {
                    case 1:
                        cadastrarAnimal(scanner, animais);
                        break;
                    case 2:
                        listarTodosAnimais(animais);
                        break;
                    case 3:
                        // listarCorredores(animais); // Descomente quando criar o método
                        break;
                    case 4:
                        // listarNadadores(animais); // Descomente quando criar o método
                        break;
                    case 5:
                        // listarVoadores(animais); // Descomente quando criar o método
                        break;
                    case 6:
                        // listarPredadores(animais); // Descomente quando criar o método
                        break;
                    case 7:
                        System.out.println("\nTotal de animais instanciados: " + Animal.getContador());
                        break;
                    case 8:
                        System.out.println("A encerrar o Zoo Digital. Até logo!");
                        break;
                    default:
                        System.out.println("Opção inválida. Escolha um número de 1 a 8.");
                }
            } catch (NumberFormatException e) {
                // Trata entradas inválidas adequadamente
                System.out.println("Entrada inválida. Por favor, digite apenas números inteiros.");
            }
        }
        scanner.close();
    }

    // --- Método Auxiliar de Exemplo ---
    private static void cadastrarAnimal(Scanner scanner, List<Animal> animais) {
        System.out.println("\n--- CADASTRAR NOVO ANIMAL ---");
        System.out.print("Nome do animal: ");
        String nome = scanner.nextLine();

        System.out.print("Idade do animal: ");
        int idade;
        try {
            idade = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Idade inválida. Cadastro cancelado.");
            return;
        }

        // Aqui você adicionaria a lógica do switch para instanciar as classes (Cachorro, etc.)
        System.out.println("Registo criado com sucesso para o animal: " + nome);
    }

    private static void listarTodosAnimais(List<Animal> animais) {
        System.out.println("\n--- TODOS OS ANIMAIS ---");
        if (animais.isEmpty()) {
            System.out.println("Nenhum animal cadastrado no zoológico.");
            return;
        }
        for (Animal a : animais) {
            System.out.println("-> Espécie: " + a.getClass().getSimpleName() + " | Nome: " + a.getNome());
        }
    }
}