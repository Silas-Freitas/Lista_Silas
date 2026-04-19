import java.util.Scanner;

public class Q15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[][] m = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                m[i][j] = sc.nextInt();
            }
        }

        boolean diagonalZero = true;
        for (int i = 0; i < n; i++) {
            if (m[i][i] != 0) diagonalZero = false;
        }

        int maior = Integer.MIN_VALUE, mi = 0, mj = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i != j && m[i][j] > maior) {
                    maior = m[i][j];
                    mi = i;
                    mj = j;
                }
            }
        }

        int menorLinha = 0, menorSoma = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            int soma = 0;
            for (int j = 0; j < n; j++) {
                soma += m[i][j];
            }
            if (soma < menorSoma) {
                menorSoma = soma;
                menorLinha = i;
            }
        }

        System.out.println("Diagonal principal com zeros: " + (diagonalZero ? "sim" : "nao"));
        System.out.println("Maior valor fora da diagonal: " + maior + " (" + mi + "," + mj + ")");
        System.out.println("Linha com menor soma: " + menorLinha);

        sc.close();
    }
}