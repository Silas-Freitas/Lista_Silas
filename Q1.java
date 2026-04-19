
import java.util.Scanner;

public class Q1 {

    public static int soma(int[] energia) {
        int soma = 0;
        for (int i = 0; i < energia.length; i++) {
            soma += energia[i];
        }
        return soma;
    }

    public static double media(int[] energia) {
        return soma(energia) / energia.length;
    }

    public static int acima(int[] energia) {
        int contador = 0;
        for (int i = 0; i < energia.length; i++) {
            if (energia[i] > media(energia)) {
                contador++;
            }
        }
        return contador;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] energia = new int[n];

        for(int i=0; i<n ; i++){
            energia[i]=sc.nextInt();
        }

        System.out.println("Consumo Total: " + soma(energia));
        System.out.printf("Consumo Médio: %.2f\n" , media(energia));
        System.out.println("Dias acima da Média: " + acima(energia));

        sc.close();
    }
    
}
