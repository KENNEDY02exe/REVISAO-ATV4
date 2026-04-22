package Lista4;

import java.util.Scanner;

public class questão11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int num = sc.nextInt();

        if ((num % 2 == 0 && num < 100) || (num % 2 != 0 && num > 100)) {
            System.out.println("O número atende à condição.");
        } else {
            System.out.println("O número NÃO atende à condição.");
        }

        sc.close();
    }
}

