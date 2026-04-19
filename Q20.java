import java.util.Scanner;

public class Q20 {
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

        int k = sc.nextInt();

        int maiorSeq = 0;
        int linhaSeq = 0;
        int inicio = 0;
        int fim = 0;

        for (int i = 0; i < l; i++) {

            int cont = 0;
            int inicioAtual = 0;

            for (int j = 0; j < c; j++) {

                if (m[i][j] > k) {
                    if (cont == 0) {
                        inicioAtual = j;
                    }
                    cont++;

                    if (cont > maiorSeq) {
                        maiorSeq = cont;
                        linhaSeq = i;
                        inicio = inicioAtual;
                        fim = j;
                    }

                } else {
                    cont = 0;
                }
            }
        }

        System.out.println("Maior sequencia acima de " + k + ": " + maiorSeq);
        System.out.println("Linha da sequencia: " + linhaSeq);
        System.out.println("Indice inicial: " + inicio);
        System.out.println("Indice final: " + fim);

        sc.close();
    }
}