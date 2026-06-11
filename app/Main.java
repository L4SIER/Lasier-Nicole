package app;

import model.Mago;
import enums.Elementos;
import enums.Raridade;
/**
 * Classe principal do sistema responsável por rodar os testes, instanciar cenários
 * e demonstrar a execução correta de todos os métodos exigidos.
 */
public class Main {
    public static void main(String[] args) {
        // Instanciação de dois objetos Magos com configurações totalmente distintas (inclusive Enums)
        Mago magoFogo = new Mago("Gandalf", 120, 12, Elementos.FOGO, Raridade.RARO, 80, 5);
        Mago magoAgua = new Mago("Poseidon", 250, 55, Elementos.AGUA, Raridade.LENDARIO, 200, 15);

         int opcao;

        // CORREÇÃO: O bloco do-while DEVE ficar obrigatoriamente dentro do método main
        do {
            imprimirMenu();
            
            // CORREÇÃO: Ajustado o nome da variável de Scanner para 'sc'
            opcao = recebeOp(sc);

            switch (opcao) {
                case 1:
                    // Executa a exibição da ficha dos dois magos
                    System.out.println("EXIBINDO FICHAS DOS PERSONAGENS <<<");
                    magoFogo.exibirFicha(); // // OVERRIDE
                    magoGelo.exibirFicha(); // // OVERRIDE
                    break;
                case 2:
                    // Executa o ataque básico abstrato dos personagens
                    System.out.println("EXECUTANDO ATAQUES BÁSICOS");
                    magoFogo.atacar(); // // CLASSE ABSTRATA
                    magoGelo.atacar(); // // CLASSE ABSTRATA
                    break;
                case 3:
                    // Executa o ataque sobrecarregado pedindo um alvo ao usuário
                    System.out.print("Digite o nome do monstro alvo para o ataque: ");
                    String alvo = sc.nextLine();
                    System.out.println("EXECUTANDO ATAQUES DIRECIONADOS");
                    magoFogo.atacar(alvo); // // OVERLOAD
                    magoGelo.atacar(alvo); // // OVERLOAD
                    break;
                case 4:
                    // Executa o método concreto herdado da superclasse
                    System.out.println("CURANDO PERSONAGENS");
                    magoFogo.curar(20);
                    magoGelo.curar(25);
                    break;
                case 5:
                    // Executa a comparação obrigatória usando os getters
                    System.out.println(" COMPARAÇÃO DE RESERVA de Mana (GETTERS)");
                    if (magoFogo.getMana() > magoGelo.getMana()) {
                        System.out.println(magoFogo.getNome() + " tem mais mana que " + magoGelo.getNome());
                    } else if (magoGelo.getMana() > magoFogo.getMana()) {
                        System.out.println(magoGelo.getNome() + " tem mais mana que " + magoFogo.getNome());
                    } else {
                        System.out.println("Ambos possuem a mesma quantidade de mana!");
                    }
                    break;
                case 0:
                    System.out.println("Programa finalizado com sucesso!");
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
        } while (opcao != 0); // CORREÇÃO: O fechamento do loop deve estar dentro do main

        sc.close();
    }

    /**
     * Imprime o menu de opções formatado para o usuário.
     */
    public static void imprimirMenu() {
        System.out.println("=== MENU DE TESTES DO RPG ===");
        System.out.println("1. Mostrar ficha dos Personagens (exibirFicha)");
        System.out.println("2. Executar Ataques Básicos (atacar)");
        System.out.println("3. Executar Ataque com Alvo (atacar sobrecarregado)");
        System.out.println("4. Curar Personagens (método concreto herdado)");
        System.out.println("5. Comparar Mana dos Magos (Uso de Getters)");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }
        
    /**
     * Captura a opção digitada e trata possíveis erros de digitação (letras em vez de números).
     */
    public static int recebeOp(Scanner sc){
        int opcao; // CORREÇÃO: Faltava o ponto e vírgula ';'
        try {
            // CORREÇÃO: Corrigido de 'interger' para 'Integer'
            opcao = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) { // CORREÇÃO: Corrigido de 'cath' para 'catch'
            // CORREÇÃO: Removido o 'x:' inválido do println
            System.out.println("Erro: Por favor, digite apenas números inteiros.");
            opcao = -1;
        }
        return opcao;
    }
}