package fase01.boletim.program;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import fase01.boletim.entities.Aluno;

public class Main {

    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        List<Aluno> alunos = new ArrayList<>();

        for (int i = 0; i < 2; i++) {
            Aluno aluno = new Aluno();
            System.out.printf("%n%d° aluno: ", i + 1);

            System.out.print("\nNome do aluno: ");
            String nome = sc.nextLine();
            aluno.setNome(nome);

            System.out.print("Nota de matemática: ");
            double notaMatematica = sc.nextDouble();
            boolean validar = aluno.validarNota(notaMatematica);

            while (!validar) {
                System.out.println("Nota inválida! Use o intervalo de 0 à 10...");

                System.out.print("Nota de matemática: ");
                notaMatematica = sc.nextDouble();
                validar = aluno.validarNota(notaMatematica);
            }

            System.out.print("Nota de física: ");
            double notaFisica = sc.nextDouble();
            validar = aluno.validarNota(notaFisica);

            while (!validar) {
                System.out.println("Nota inválida! Use o intervalo de 0 à 10...");

                System.out.print("Nota de física: ");
                notaFisica = sc.nextDouble();
                validar = aluno.validarNota(notaFisica);
            }

            sc.nextLine();
            aluno.setNotaMatematica(notaMatematica);
            aluno.setNotaFisica(notaFisica);
            alunos.add(aluno);
        }

        System.out.println("\n=== Estatísticas ===");
        System.out.print("<> Nome do aluno: ");
        String nome = sc.nextLine();

        Aluno escolha = null;

        for (Aluno a : alunos) {
            if (a.getNome().equalsIgnoreCase(nome)) {
                escolha = a;
                break;
            }
        }

        if (escolha != null) {
            System.out.println("\n=== Notas ===");
            System.out.printf("%n1. Matemática: %.2f", escolha.getNotaMatematica());
            System.out.printf("%n2. Física: %.2f", escolha.getNotaFisica());
            System.out.printf("%n3. Média: %.2f", escolha.media());
            System.out.printf("%n4. Maior nota: %s", escolha.maiorNota());
            System.out.printf("%n5. Menor nota: %s", escolha.menorNota());
            System.out.printf("%n6. Ranking de media: %S", escolha.rankingMedia());
            System.out.printf("%n7. Notas ordenadas: %S", escolha.mostrarNotas());
        }

        else {
            System.out.println("Aluno não encontrado...");
        }
    }
}
