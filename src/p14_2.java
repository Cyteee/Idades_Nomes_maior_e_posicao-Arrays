import java.util.Locale;
import java.util.Scanner;

public class p14_2 {
    static void main() {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite a quantidade de numeros que deseja mostrar: ");
        int N = sc.nextInt();

        double[] vet = new double[N];
        String[] nomes = new String[N];
        int[] idades = new int[N];

        System.out.printf("Digite %d nomes: %n", N);

        for (int i = 0; i<N; i++){
            nomes[i] = sc.next();
        }

        System.out.printf("Digite %d idades: %n", N);

        for (int i = 0; i<N; i++){
            idades[i] = sc.nextInt();
        }

        int maior = idades[0];
        int posicaoMaior = 0;

        for (int i = 0; i<N; i++){
            if (idades[i] > maior){
                maior = idades[i];
                posicaoMaior = i;
            }
        }

        System.out.printf("A maior idade e: %d%n", maior);
        System.out.printf("A pessoa mais velha e: %s%n", nomes[posicaoMaior]);

        sc.close();
    }
}
