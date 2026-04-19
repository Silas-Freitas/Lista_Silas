import java.util.Scanner;
public class Q5 {

    public static int maior(int[] dias) {
        int maior = dias[0];
        for (int i = 0; i < dias.length; i++) {
            if (maior < dias[i]) {
                maior = dias[i] ;
            }
        }
        return maior;
    }

    public static int menor(int[] dias) {
        int menor = dias[0];
        for (int i = 0; i < dias.length; i++) {
            if (menor > dias[i]) {
                menor = dias[i];
            }
        }
        return menor;
    }

    public static int diferença(int[] dias) {
        int crescimento = 0;
        for (int i = 1; i < dias.length; i++) {
            if (i - (i + 1) < i) {
                int diferença = dias[i] - dias[i - 1];

                if (diferença > crescimento) {
                    crescimento = diferença;
                }
            }
        }
        return crescimento;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int []dias = new int[n];

        for(int i =0; i<n; i++){
            dias[i]=sc.nextInt();
        }

        System.out.println("maior: "+ maior(dias));
        System.out.println("menor: "+ menor(dias));
        System.out.println("Maior diferença: "+ diferença(dias));
    }
}
