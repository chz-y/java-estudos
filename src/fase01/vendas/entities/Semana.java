package fase01.vendas.entities;

import java.util.Arrays;

public class Semana {
    private String[] dias = {"Segunda", "Terça", "Quarta", "Quinta", "Sexta", "Sábado", "Domingo"};

    private double[] valorVendidoPorDia = new double[dias.length];

    public String[] mostrarDias() {
        return Arrays.copyOf(dias, dias.length);
    }

    public double[] mostrarValorVendido() {
        return Arrays.copyOf(valorVendidoPorDia, valorVendidoPorDia.length);
    }

    public void addValorVendido(double valor, int indice) {
        valorVendidoPorDia[indice] = valor;
    }

    public double totalVendido() {
        double sum = 0;
        for (double v : valorVendidoPorDia) {
            sum += v;
        }

        return sum;
    }

    public double mediaPorDia() {
        return totalVendido() / dias.length;
    }

    public String melhorDia() {
        double valorMax = valorVendidoPorDia[0];
        String diaMax = dias[0];

        for (int i = 0; i < dias.length; i++) {
            if (valorVendidoPorDia[i] > valorMax) {
                valorMax = valorVendidoPorDia[i];
                diaMax = dias[i];
            }
        }

        return String.format("%s (R$ %,.2f)", diaMax, valorMax);
    }

    public String piorDia() {
        double valorMin = valorVendidoPorDia[0];
        String diaMin = dias[0];

        for (int i = 0; i < dias.length; i++) {
            if (valorVendidoPorDia[i] < valorMin) {
                valorMin = valorVendidoPorDia[i];
                diaMin = dias[i];
            }
        }

        return String.format("%s (R$ %,.2f)", diaMin, valorMin);
    }

    public String[] diasAcimaMedia() {

        int qtd = 0;
        for (double v : valorVendidoPorDia) {
            if (v > mediaPorDia()) {
                qtd++;
            }
        }

        String[] diasAcimaMedia = new String[qtd];

        int j = 0;
        for (int i = 0; i < valorVendidoPorDia.length; i++) {
            if (valorVendidoPorDia[i] > mediaPorDia()) {
                diasAcimaMedia[j] = dias[i];
                j++;
            }
        }

        return diasAcimaMedia;
    }
}
