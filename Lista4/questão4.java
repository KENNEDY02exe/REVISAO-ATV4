package Lista4;

import java.util.Scanner;

public class questão4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int idade;
        System.out.println("Insira sua idade,e depois classifque se o nadador e:infantil,juvenil,sênior");
        System.out.println("Digite a idade do nadador");
        idade = sc.nextInt();
        if (idade >= 5 && idade <= 7) {
            System.out.println("o nadador é infantil");

        } else if (idade >= 8 && idade <= 17) {
            System.out.println("o nadador e juvenil");
        } else
        if (idade >= 18) {
            System.out.println("o nadador e Sênior");
        }
        sc.close();

    }
}
