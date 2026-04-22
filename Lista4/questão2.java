package Lista4;

import java.util.Scanner;

public class questão2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         int num1,num2,num3;
        System.out.println("Digite  tres números, e logo após verifique se eles podem formar um triângulo ");
        System.out.println("Insira o primeiro número");
        num1= sc.nextInt();
        System.out.println("Digite o segundo número");
        num2= sc.nextInt();
        System.out.println("Digite o terceiro número");
        num3= sc.nextInt();

        if (num1 < num2+ num3 && num2 < num1 + num3 && num3 < num1 + num2) {
            System.out.println("Os  lados formam um triangulo");

        }else {
            System.out.println("OS lados nao formam um triangulo");

        }
        sc.close();


    }
}
