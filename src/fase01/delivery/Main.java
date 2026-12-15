package fase01.delivery;

import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;


public class Main {

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("\n<=== Entregas do dia - Hamburgueria do Seu Jorge ===>");

        int qtdEntregas;

        while (true) {
            try {
                System.out.print("\n<> Quantas entregas foram feitas hoje? ");
                qtdEntregas = sc.nextInt();

                qtdEntregas = validarQtdEntregas(sc, qtdEntregas);
                break;
            }

            catch (InputMismatchException e) {
                System.out.println("<!> Apenas números inteiros.");
                sc.nextLine(); // Limpar buffer
            }
        }


        int[] tempoEntregas = new int[qtdEntregas];
        for (int i = 0; i < tempoEntregas.length; i++) {
            while (true) {
                try {
                    sc.nextLine(); // Limpar buffer

                    System.out.printf("<> Tempo da %d° entrega (em minutos): ", i + 1);
                    int tempoEntrega = sc.nextInt();
                    tempoEntrega = validarTempoEntrega(sc, tempoEntrega);

                    tempoEntregas[i] = tempoEntrega;
                    break;
                }

                catch (InputMismatchException e) {
                    System.out.println("<!> Apenas números inteiros.");
                }
            }
        }

        System.out.println("\n================== RELATÓRIO DO DIA ==================");

        Estatisticas.entregasEmOrdem(tempoEntregas);
        Estatisticas.maisRapidaParaMaisLenta(tempoEntregas);
        Estatisticas.entregaMaisRapidaMaisLenta(tempoEntregas);
        Estatisticas.media(tempoEntregas);
        Estatisticas.mediana(tempoEntregas, qtdEntregas);
        Estatisticas.tresMaisLentas(tempoEntregas);
        System.out.printf("\n8) Conferência (ordem original): %s", Arrays.toString(tempoEntregas));

    }

    static int validarQtdEntregas(Scanner sc, int qtdEntregas) {
        int quantidadeEntregas = qtdEntregas;

        while (quantidadeEntregas < 1 || quantidadeEntregas > 50) {
            try {
                sc.nextLine(); // Limpar buffer

                System.out.println("\n<!> Quantidade de entregas inválida. (1 - 50)");
                System.out.print("Digite novamente: ");
                quantidadeEntregas = sc.nextInt();
            }
            catch (InputMismatchException e) {
                System.out.println("\n<!> Digite apenas números inteiros.");
            }
        }

        return quantidadeEntregas;
    }

    static int validarTempoEntrega(Scanner sc, int tempo) {
        int tempoEntrega = tempo;

        while (tempoEntrega <= 0) {
            try {
                System.out.println("<!> Tempo inválido, apenas números positivos!");

                System.out.print("Digite novamente: ");
                tempoEntrega = sc.nextInt();
            }
            catch (InputMismatchException e) {
                System.out.println("<!> Apenas números inteiros.");
            }
        }

        return tempoEntrega;
    }
}
