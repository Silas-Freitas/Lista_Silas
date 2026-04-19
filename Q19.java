import java.util.Scanner;

public class Q19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[][] m = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                m[i][j] = sc.nextInt();
            }
        }

        int somaRef = 0;
        for (int j = 0; j < n; j++) {
            somaRef += m[0][j];
        }

        int diferencas = 0;

        for (int i = 0; i < n; i++) {
            int soma = 0;
            for (int j = 0; j < n; j++) {
                soma += m[i][j];
            }
            if (soma != somaRef) diferencas++;
        }

        for (int j = 0; j < n; j++) {
            int soma = 0;
            for (int i = 0; i < n; i++) {
                soma += m[i][j];
            }
            if (soma != somaRef) diferencas++;
        }

        int somaDiag1 = 0;
        for (int i = 0; i < n; i++) {
            somaDiag1 += m[i][i];
        }
        if (somaDiag1 != somaRef) diferencas++;

        int somaDiag2 = 0;
        for (int i = 0; i < n; i++) {
            somaDiag2 += m[i][n - 1 - i];
        }
        if (somaDiag2 != somaRef) diferencas++;

        if (diferencas == 0) {
            System.out.println("Matriz consistente: sim");
            System.out.println("Valor comum das somas: " + somaRef);
        } else {
            System.out.println("Matriz consistente: nao");
            System.out.println("Quantidade de estruturas com soma diferente da primeira linha: " + diferencas);
        }

        sc.close();
    }
}