
import java.util.Arrays;
import java.util.Scanner;

public class Q6 {

    public static double lento(double[] tempo) {
        double maior = tempo[0];
        for (int i = 0; i < tempo.length; i++) {
            if (maior < tempo[i]) {
                maior = tempo[i];
            }
        }
        return maior;
    }

    public static double rapido(double[] tempo) {
        double menor = tempo[0];
        for (int i = 0; i < tempo.length; i++) {
            if (menor > tempo[i]) {
                menor = tempo[i];
            }
        }
        return menor;
    }

    public static double[] menores(double[] tempo) {
        Arrays.sort(tempo);
        return new double[]{
            tempo[0], tempo[1], tempo[2]
        };
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        double[] tempo = new double[n];

        for (int i = 0; i < n; i++) {
            tempo[i] = sc.nextDouble();
        }
        System.out.println("Melhor tempo: " + rapido(tempo) );
        System.out.println("Pior tempo: " + lento(tempo));
        System.out.println("Três Melhores Tempos: ");

        double[] menores = menores(tempo);

        for(int i=0; i <menores.length; i++){
            System.out.print(menores[i] + " ");
        }
    }
}
