import java.util.Scanner;

public class Q3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        double[] precos = new double[n];

        // leitura dos preços
        for (int i = 0; i < n; i++) {
            precos[i] = sc.nextDouble();
        }

        int p = sc.nextInt();

        double totalAntes = 0;
        double totalDepois = 0;

        double[] novos = new double[n];

        // cálculo
        for (int i = 0; i < n; i++) {

            totalAntes += precos[i];

            novos[i] = precos[i] + (precos[i] * p / 100.0);

            totalDepois += novos[i];
        }

        // saída
        System.out.println("Novos precos:");
        for (int i = 0; i < n; i++) {
            System.out.printf("%.2f ", novos[i]);
        }
        System.out.println();

        System.out.printf("Total antes do reajuste: %.2f\n", totalAntes);
        System.out.printf("Total depois do reajuste: %.2f\n", totalDepois);

        sc.close();
    }
}