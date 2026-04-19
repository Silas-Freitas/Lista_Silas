import java.util.Scanner;

public class Q17 {

    public static int maxSubarray(int[] arr) {
        int max = arr[0], atual = arr[0];

        for (int i = 1; i < arr.length; i++) {
            atual = Math.max(arr[i], atual + arr[i]);
            max = Math.max(max, atual);
        }
        return max;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int l = sc.nextInt();
        int c = sc.nextInt();

        int[][] m = new int[l][c];

        for (int i = 0; i < l; i++) {
            for (int j = 0; j < c; j++) {
                m[i][j] = sc.nextInt();
            }
        }

        int maiorLinha = Integer.MIN_VALUE, idxLinha = 0;

        for (int i = 0; i < l; i++) {
            int soma = maxSubarray(m[i]);
            if (soma > maiorLinha) {
                maiorLinha = soma;
                idxLinha = i;
            }
        }

        int maiorCol = Integer.MIN_VALUE, idxCol = 0;

        for (int j = 0; j < c; j++) {
            int[] col = new int[l];
            for (int i = 0; i < l; i++) col[i] = m[i][j];

            int soma = maxSubarray(col);
            if (soma > maiorCol) {
                maiorCol = soma;
                idxCol = j;
            }
        }

        System.out.println("Maior soma contigua em linha: " + maiorLinha);
        System.out.println("Linha da maior soma contigua: " + idxLinha);
        System.out.println("Maior soma contigua em coluna: " + maiorCol);
        System.out.println("Coluna da maior soma contigua: " + idxCol);

        sc.close();
    }
}