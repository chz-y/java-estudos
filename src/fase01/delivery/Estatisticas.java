package fase01.delivery;

import java.util.Arrays;

/**
 * Cálculos sobre os tempos de entrega.
 *
 * Classe utilitária, como Math e Arrays: só métodos static que RECEBEM dados
 * e DEVOLVEM resultados (return). Ela nunca imprime nada e nunca lê do teclado:
 * essa conversa com o usuário é responsabilidade do Main.
 */
public class Estatisticas {

    // Construtor privado: impede que alguém faça "new Estatisticas()".
    // Não faz sentido criar um objeto desta classe, ela só agrupa cálculos.
    private Estatisticas() {
    }

    /**
     * Devolve uma CÓPIA ordenada do menor para o maior.
     * O array recebido não é alterado (Arrays.sort mexe só na cópia).
     */
    public static int[] ordenada(int[] tempos) {
        int[] copia = Arrays.copyOf(tempos, tempos.length);
        Arrays.sort(copia);
        return copia;
    }

    /** Média simples. A ordem dos elementos não importa aqui. */
    public static double media(int[] tempos) {
        int soma = 0;
        for (int t : tempos) {
            soma += t;
        }
        return (double) soma / tempos.length;
    }

    /**
     * Valor do meio. ATENÇÃO: espera o array JÁ ORDENADO.
     *   ímpar, ex. 7 elementos: meio = 7 / 2 = 3 → o elemento de índice 3
     *   par,   ex. 4 elementos: meio = 4 / 2 = 2 → média dos índices 1 e 2
     */
    public static double mediana(int[] ordenados) {
        int meio = ordenados.length / 2;

        if (ordenados.length % 2 == 1) {
            return ordenados[meio];
        }

        // 2.0 (e não 2) força a divisão com casas decimais: (20 + 30) / 2.0 = 25.0
        return (ordenados[meio - 1] + ordenados[meio]) / 2.0;
    }

    /**
     * As 'quantidade' maiores, da maior para a menor. ATENÇÃO: espera o array JÁ ORDENADO.
     * Se existirem menos elementos que 'quantidade', devolve todos (sem inventar zeros).
     */
    public static int[] maisLentas(int[] ordenados, int quantidade) {
        // Com 2 entregas e quantidade 3, o resultado tem só 2 posições.
        int tamanho = Math.min(quantidade, ordenados.length);
        int[] resultado = new int[tamanho];

        // O array está ordenado, então as maiores estão no FIM: percorremos de trás para frente.
        for (int i = 0; i < tamanho; i++) {
            resultado[i] = ordenados[ordenados.length - 1 - i];
        }

        return resultado;
    }
}
