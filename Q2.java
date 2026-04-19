
import java.util.Scanner;

public class Q2 {

    public static double maior(int[] notas) {
        double maior = notas[0];
        for (int i = 0; i < notas.length; i++) {
            if (notas[i] > maior) {
                maior = notas[i];
            }
        }
        return maior;
    }

    public static double menor(int[] notas) {
        double menor = notas[0];
        for (int i = 0; i < notas.length; i++) {
            if (menor > notas[i]) {
                menor = notas[i];
            }
        }
        return menor;
    }

    public static double media(int[] notas) {
        int soma = 0;
        for (int i = 0; i < notas.length; i++) {
            soma += notas[i];
        }
        return soma / notas.length;
    }

    public static int ascima(int[] notas) {
        int maiores = 0;
        for (int i = 0; i < notas.length; i++) {
            if (notas[i] > 7) {
                maiores++;
            }
        }
        return maiores;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] notas = new int[n];
        for (int i = 0; i < n; i++) {
            notas[i] = sc.nextInt();
        }

        System.out.println("Maior Nota: " + maior(notas));
        System.out.println("Menor Nota: " + menor(notas));
        System.out.println("Média da turma: " + media(notas));
        System.out.println("Quantidade de aprovados: " + ascima(notas));

        sc.close();
    }

}
