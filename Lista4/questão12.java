package Lista4;

import java.util.Scanner;

public class questão12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o valor do produto: ");
        double valor = sc.nextDouble();

        System.out.println("Código de pagamento:");
        System.out.println("1 - À vista (10% de desconto)");
        System.out.println("2 - Cartão (5% de desconto)");
        System.out.println("3 - 2x (preço normal)");
        int codigo = sc.nextInt();

        double valorFinal;
        valorFinal = 0;

        if (codigo == 1) {
            valorFinal = valor * 0.90;
        } else if (codigo == 2) {
            valorFinal = valor * 0.95;
        } else if (codigo == 3) {
            valorFinal = valor;
        } else {
            System.out.println("Código inválido!");
            sc.close();
        }

        System.out.printf("Valor final: R$ %.2f", valorFinal);

        sc.close();
    }
}

