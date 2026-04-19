import java.util.Scanner;

public class Q12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int l = sc.nextInt();
        int c = sc.nextInt();

        int total = l * c;
        int[] vetor = new int[total];

        for (int i = 0; i < total; i++) {
            vetor[i] = sc.nextInt();
        }

        int r = sc.nextInt();
        int s = sc.nextInt();

        if (r * s != total) {
            System.out.println("Reorganizacao impossivel");
        } else {
            System.out.println("Matriz reorganizada:");

            int k = 0;
            for (int i = 0; i < r; i++) {
                for (int j = 0; j < s; j++) {
                    System.out.print(vetor[k++] + " ");
                }
                System.out.println();
            }
        }

        sc.close();
    }
}