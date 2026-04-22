package Lista4;

import java.util.Scanner;

public class questão3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int lado1,lado2,lado3;

        System.out.println("digite tres números,e ver se forma um triamgulo,caso formar classifique ele como Equilátero, Isósceles ou Escaleno. ");
        System.out.println("Digite o primeiro número");
        lado1= sc.nextInt();
        System.out.println("Digite o segundo número");
        lado2= sc.nextInt();
        System.out.println("Digite o terciro número");
        lado3= sc.nextInt();
        // Verifica se forma um triângulo
        if (lado1 <lado2 +lado3 && lado2<lado1 +lado3 && lado3<lado1 +lado2 ) {
            String soma = (lado1 == lado2 && lado2 == lado3) ? "Equilátero" : (lado1 == lado2 || lado1 == lado3 || lado2 == lado3) ? "Isósceles" : "Escaleno";

            System.out.println("triangulo" + soma);
        }
            else{
                System.out.println("Os valores nao formam um triangulo");

            }
            sc.close();


    }

}
