package Lista4;

import java.util.Scanner;

public class questão13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número de 4 dígitos: ");
        int num = sc.nextInt();

        if (num >= 1000 && num <= 9999) {
            int primeiros = num / 100;
            int ultimos = num % 100;

            int soma = primeiros + ultimos;
            int resultado = soma * soma;

            if (resultado == num) {
                System.out.println("É um número mágico!");
            } else {
                System.out.println("Não é um número mágico.");
            }
        } else {
            System.out.println("Número inválido! Digite um número de 4 dígitos.");
        }

        sc.close();
    }
}
