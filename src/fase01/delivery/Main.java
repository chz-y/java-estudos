package fase01.delivery;

import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Conversa com o usuário: lê os tempos e mostra o relatório.
 * Os cálculos ficam no Estatisticas; aqui só pedimos os resultados e imprimimos.
 */
public class Main {

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Entregas do dia — Hamburgueria do Seu Jorge ===");
        System.out.println();

        // ---------- 1) ENTRADA ----------
        // O mesmo método serve para as duas leituras: só mudam a pergunta, os limites e a mensagem.
        int quantidade = lerInteiro(sc, "Quantas entregas hoje? ", 1, 50,
                "Quantidade inválida: informe de 1 a 50.");

        // O tamanho do array vem de uma variável: só sabemos quantas entregas depois de perguntar.
        int[] tempos = new int[quantidade];
        for (int i = 0; i < tempos.length; i++) {
            // Integer.MAX_VALUE = o maior int que existe, ou seja, "sem limite máximo".
            tempos[i] = lerInteiro(sc, "Tempo da entrega " + (i + 1) + " (min): ", 1, Integer.MAX_VALUE,
                    "Tempo inválido: deve ser maior que zero.");
        }

        // ---------- 2) CÁLCULOS ----------
        // O Estatisticas DEVOLVE cada resultado, e o Main guarda em variáveis.
        // O array ordenado é calculado UMA vez e reaproveitado pela mediana e pelas mais lentas.
        int[] ordenados = Estatisticas.ordenada(tempos);
        double media = Estatisticas.media(tempos);
        double mediana = Estatisticas.mediana(ordenados);
        int[] maisLentas = Estatisticas.maisLentas(ordenados, 3);

        // ---------- 3) SAÍDA ----------
        // Com o array ordenado, a mais rápida é o primeiro elemento e a mais lenta é o último:
        // não precisa de método nem de laço para isso.
        System.out.println();
        System.out.println("================== RELATÓRIO DO DIA ==================");
        System.out.printf("Ordem das entregas:            %s%n", Arrays.toString(tempos));
        System.out.printf("Da mais rápida à mais lenta:   %s%n", Arrays.toString(ordenados));
        System.out.printf("Mais rápida:                   %d min%n", ordenados[0]);
        System.out.printf("Mais lenta:                    %d min%n", ordenados[ordenados.length - 1]);
        System.out.printf("Média:                         %.1f min%n", media);
        System.out.printf("Mediana:                       %.1f min%n", mediana);
        System.out.printf("3 mais lentas:                 %s%n", juntar(maisLentas));
        System.out.printf("Conferência (ordem original):  %s%n", Arrays.toString(tempos));
    }

    /**
     * Pergunta, valida e repete até receber um inteiro entre minimo e maximo.
     * É o mesmo padrão do lerNota do Boletim: um while(true) que só termina no return.
     */
    static int lerInteiro(Scanner sc, String pergunta, int minimo, int maximo, String mensagemForaDoLimite) {
        while (true) {
            System.out.print(pergunta);

            try {
                int valor = sc.nextInt();

                if (valor >= minimo && valor <= maximo) {
                    return valor; // única saída do laço: um valor válido
                }

                System.out.println(mensagemForaDoLimite);
            } catch (InputMismatchException e) {
                System.out.println("Digite apenas números inteiros.");
                sc.nextLine(); // descarta o texto inválido; sem isto, o laço fica infinito
            }
        }
    }

    /** Transforma [95, 45, 38] no texto "95, 45, 38" (vírgula só ENTRE os valores). */
    static String juntar(int[] valores) {
        String texto = "";
        for (int i = 0; i < valores.length; i++) {
            if (i > 0) {
                texto += ", ";
            }
            texto += valores[i];
        }
        return texto;
    }
}
