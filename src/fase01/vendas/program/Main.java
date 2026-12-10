package fase01.vendas.program;

import java.util.InputMismatchException;
import java.util.Scanner;

import fase01.vendas.entities.Semana;

public class Main {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Semana semana = new Semana();
        String[] dias = semana.mostrarDias();

        for (int i = 0; i < dias.length; i++) {
            while (true) {
                try {
                    System.out.printf("%nInforme o valor vendido %s: ", dias[i]);
                    double valor = sc.nextDouble();
                    semana.addValorVendido(validarValor(sc, valor, dias[i]), i);
                    break;
                }

                catch (InputMismatchException e) {
                    System.out.println("Digite apenas números.");
                    sc.nextLine();
                }
            }
        }

        double totalVendido = semana.totalVendido();

        double mediaPorDia = semana.mediaPorDia();

        String melhorDia = semana.melhorDia();

        String piorDia = semana.piorDia();

        String[] diasAcimaMedia = semana.diasAcimaMedia();

        // Output
        System.out.println("\n======== Resumo da semana ========");
        System.out.printf("Total vendido: R$ %,.2f", totalVendido);
        System.out.printf("%nMédia por dia: R$ %,.2f", mediaPorDia);
        System.out.printf("%nMelhor dia: %s", melhorDia);
        System.out.printf("%nPior dia: %s", piorDia);

        if (diasAcimaMedia.length == 0) {
            System.out.println("\nAcima da média: nenhum");
        }

        else {
            System.out.println("\nAcima da média: " + String.join(", ", diasAcimaMedia));
        }
    }

    public static double validarValor(Scanner sc, double valor, String dia) {
        while (valor < 0) {
            System.out.println("Digite apenas valores positivos.");
            System.out.printf("Digite novamente o valor vendido %s: ", dia);
            valor = sc.nextDouble();
        }

        return valor;
    }
}
