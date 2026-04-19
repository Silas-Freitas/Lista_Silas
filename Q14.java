import java.util.Scanner;

public class Q14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int l = sc.nextInt();
        int c = sc.nextInt();

        int[][] m = new int[l][c];

        int somaTotal = 0;

        for (int i = 0; i < l; i++) {
            for (int j = 0; j < c; j++) {
                m[i][j] = sc.nextInt();
                somaTotal += m[i][j];
            }
        }

        double media = (double) somaTotal / (l * c);

        int maiorLinha = 0, somaMaiorLinha = Integer.MIN_VALUE;

        for (int i = 0; i < l; i++) {
            int soma = 0;
            for (int j = 0; j < c; j++) {
                soma += m[i][j];
            }
            if (soma > somaMaiorLinha) {
                somaMaiorLinha = soma;
                maiorLinha = i;
            }
        }

        int menorColuna = 0, somaMenorColuna = Integer.MAX_VALUE;

        for (int j = 0; j < c; j++) {
            int soma = 0;
            for (int i = 0; i < l; i++) {
                soma += m[i][j];
            }
            if (soma < somaMenorColuna) {
                somaMenorColuna = soma;
                menorColuna = j;
            }
        }

        int cont = 0;
        for (int i = 0; i < l; i++) {
            for (int j = 0; j < c; j++) {
                if (m[i][j] > media) cont++;
            }
        }

        System.out.println("Linha com maior soma: " + maiorLinha);
        System.out.println("Coluna com menor soma: " + menorColuna);
        System.out.printf("Media geral: %.2f\n", media);
        System.out.println("Quantidade acima da media: " + cont);

        sc.close();
    }
}