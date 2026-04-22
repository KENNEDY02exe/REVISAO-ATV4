package Lista4;

import java.util.Scanner;

public class questão7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1,num2;
        System.out.println("Digite dois números,e informe se ele é multiplo de 7 ou multiplo de 11");
        System.out.println("Insira o primeiro número");
        num1= sc.nextInt();
        System.out.println("Insira o segundo número");
        num2= sc.nextInt();

        if (num1%7==0){
            System.out.println("O número e multiplo de 7");
        }
    }

}
