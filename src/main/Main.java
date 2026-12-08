package main;

import entities.NumberStats;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    static void main(String[] args) {

        NumberStats num = new NumberStats();
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < 5; i++) {
            boolean valid = false;

            while (!valid) {
                try {
                    System.out.printf("%d° - Digite um número: ", i + 1);
                    int number = sc.nextInt();
                    valid = true;
                    num.addNumbers(number);
                }

                catch (InputMismatchException e) {
                    System.out.println("Erro: digite apenas números inteiros.");
                    sc.nextLine();
                }
            }
        }

        // Output terminal
        System.out.println("\n======================= RESULTADOS =======================");

        System.out.printf("1) Média - %.1f", num.average());
        System.out.printf("%n2) Soma - %d", num.sum());
        System.out.printf("%n3) Maior números - %d", num.maxNum());
        System.out.printf("%n4) Número de pares - %d", num.countEven());

        System.out.println("\n5) Pares:");
        for (Integer n : num.getEvens()) {
            System.out.println(n);
        }

        sc.close();
    }
}
