
import java.util.Scanner;

public class Q4 {

    public static int encontrar(int[] cod, int b) {
        for (int i = 0; i < cod.length; i++) {
            if (cod[i] == b) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] precos = new int[n];
        for (int i = 0; i < n; i++) {
            precos[i] = sc.nextInt();
        }
        int busca = sc.nextInt();

        int posição = encontrar(precos, busca);

        if (posição != -1) {
            System.out.println("Código encontrado");
            System.out.println("Posição: " + posição);
        } else {
            System.out.println("Código não encontrado");
        }
        sc.close();
    }
}
