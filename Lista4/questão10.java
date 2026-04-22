package Lista4;

import java.util.Scanner;

public class questão10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Hora de início (0 a 23): ");
        int inicio = sc.nextInt();

        System.out.print("Hora de fim (0 a 23): ");
        int fim = sc.nextInt();

        int duracao;

        if (fim > inicio) {
            duracao = fim - inicio;
        } else {
            duracao = (24 - inicio) + fim;
        }

        System.out.println("Duração do jogo: " + duracao + " hora(s)");

        sc.close();
    }
}

