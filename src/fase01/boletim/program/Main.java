package fase01.boletim.program;

import java.util.ArrayList;
import java.util.InputMismatchException;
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

            double notaMatematica = lerNota(sc, "matemática");
            double notaFisica = lerNota(sc, "física");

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

    static double lerNota(Scanner sc, String materia) {
        while (true) {
            System.out.print("Nota de " + materia + ": ");

            try {
                double nota = sc.nextDouble();

                if (Aluno.validarNota(nota)) {
                    return nota;
                }

                System.out.println("Nota inválida! Use o intervalo de 0 a 10.");
            }

            catch (InputMismatchException e) {
                System.out.println("Digite apenas números.");
                sc.nextLine();
            }
        }
    }
}
