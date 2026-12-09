package fase01.boletim.entities;

import java.util.Arrays;
import java.util.Scanner;

public class Aluno {

    // atributos
    String nome;
    double notaMatematica;
    double notaFisica;

    // construtor
    public Aluno() {

    }

    // getters e setters
    public double getNotaMatematica() {
        return notaMatematica;
    }

    public double getNotaFisica() {
        return notaFisica;
    }

    public String getNome() {
        return nome;
    }

    public void setNotaMatematica(double nota) {
        this.notaMatematica = nota;
    }

    public void setNotaFisica(double nota) {
        this.notaFisica = nota;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }


    // métodos
    public static boolean validarNota(double nota) {
        return nota >= 0 && nota <= 10;
    }

    public String mostrarNotas() {
        double[] notas = {notaMatematica, notaFisica};
        return Arrays.toString(Arrays.stream(notas).sorted().toArray());
    }

    public String maiorNota() {
        if (notaFisica > notaMatematica) {
            return "Física";
        }

        else if (notaMatematica > notaFisica) {
            return "Matemática";
        }

        else {
            return "Ambas";
        }
    }

    public String menorNota() {
        if (notaFisica > notaMatematica) {
            return "Matemática";
        }

        else if (notaMatematica > notaFisica) {
            return "Física";
        }

        else {
            return "Ambas";
        }
    }

    public double media() {
        return (notaMatematica + notaFisica) / 2;
    }

    public String rankingMedia() {
        double media = media();

        String rankMedia = switch ((int) media) {
            case 10, 9 -> "A";
            case 8, 7 -> "B";
            case 6, 5 -> "C";
            default -> "D";
        };

        return rankMedia;
    }

}
