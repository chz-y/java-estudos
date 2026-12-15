package fase01.delivery;

import java.util.Arrays;

public class Estatisticas {

    public static void entregasEmOrdem(int[] entregas) {

        System.out.printf("\n1) Entregas em ordem: %s", Arrays.toString(entregas));

    }

    public static void maisRapidaParaMaisLenta(int[] entregas) {
        int[] copiaEntregas = entregas.clone();
        Arrays.sort(copiaEntregas);

        System.out.printf("\n2) Mais rápido para o mais lento: %s", Arrays.toString(copiaEntregas));
    }

    public static void entregaMaisRapidaMaisLenta(int[] entregas) {
        int maisRapida = entregas[0];
        int maisLenta = entregas[0];

        for (int e : entregas) {
            if (e > maisLenta) {
                maisLenta = e;
            }

            else if (e < maisRapida) {
                maisRapida = e;
            }
        }

        System.out.printf("\n3) Entrega mais rápida: %d min", maisRapida);
        System.out.printf("\n4) Entrega mais lenta: %d min", maisLenta);
    }

    public static void media(int[] entregas) {
        int sum = 0;
        int tamanho = entregas.length;

        for (int e : entregas) {
            sum += e;
        }

        double media = (double) sum / tamanho;

        System.out.printf("\n5) Tempo médio de entrega: %.1f min", media);
    }

    public static void mediana(int[] entregas, int qtd) {
        double mediana;
        int indice = (qtd - 1) / 2;

        if (qtd % 2 == 0) {
            int indice1 = indice;
            int indice2 = indice + 1;

            mediana = (double) (entregas[indice1] + entregas[indice2]) / 2;
        }

        else {
            mediana = entregas[indice];
        }

        System.out.printf("\n6) Mediana: %.1f min", mediana);
    }

    public static void tresMaisLentas(int[] entregas) {
        int[] maisLentas = new int[3];
        int[] usados = {-1, -1, -1};

        for (int i = 0; i < maisLentas.length; i++) {

            int maisLenta = 0;
            int indiceMaisLenta = -1;

            for (int j = 0; j < entregas.length; j++) {
                if (entregas[j] > maisLenta && !contem(usados, j)) {
                    maisLenta = entregas[j];
                    indiceMaisLenta = j;
                }
            }

            usados[i] = indiceMaisLenta;
            maisLentas[i] = maisLenta;
        }

        System.out.printf("\n7) Três mais lentas: %d, %d e %d", maisLentas[0], maisLentas[1], maisLentas[2]);
    }

    public static boolean contem(int[] lista, int num) {
        boolean contem = false;

        for (int i : lista) {
            if (num == i) {
                contem = true;
            }
        }

        return contem;
    }
}
