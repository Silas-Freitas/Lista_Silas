
import java.util.Scanner;

public class Q8 {

    public static double[] aluno(double nota[][]) {
        double[] notasAluno = new double[nota.length];
        for (int i = 0; i < nota.length; i++) {
            double somador = 0;
            for (int j = 0; j < nota[i].length; j++) {
                somador += nota[i][j];
            }
            double media = somador / nota[i].length;
            notasAluno[i] = media;
        }
        return notasAluno;
    }

    public static double[] avalicao(double nota[][]) {
        double[] notasAluno = new double[nota.length];
        for (int i = 0; i < nota.length; i++) {
            double somador = 0;
            for (int j = 0; j < nota[i].length; j++) {
                somador += nota[j][i];
            }
            double media = somador / nota.length;
            notasAluno[i] = media;
        }
        return notasAluno;
    }

    public static int aprovados(double[] mediasAlunos) {
        int contador = 0;

        for (int i = 0; i < mediasAlunos.length; i++) {
            if (mediasAlunos[i] >= 7.0) {
                contador++;
            }
        }

        return contador;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int l = sc.nextInt();
        int c = sc.nextInt();

        double[][] mat = new double[l][c];

        for (int i = 0; i < l; i++) {
            for (int j = 0; j < c; j++) {
                mat[i][j] = sc.nextDouble();
            }
        }

        double[] alunos = aluno(mat);

        for (int i = 0; i < alunos.length; i++) {
            System.out.println("Média do aluno " + i + ": " + alunos[i]);
        }

        double[] avaliacao = avalicao(mat);
        for (int i = 0; i < avaliacao.length; i++) {
            System.out.print("Média da avaliação " + i + ": " + avaliacao[i]);
        }
        
        int qtd = aprovados(alunos);
        System.out.println("Quantidade de alunos aprovados: " + qtd);

        sc.close();
    }
}
