package Lista4;

import java.util.Scanner;

public class questão8 {
    public static void main(String[] args){

    Scanner sc = new Scanner(System.in);

            System.out.print("Digite seu peso (kg): ");
    double peso = sc.nextDouble();

            System.out.print("Digite sua altura (m): ");
    double altura = sc.nextDouble();

    double imc = peso / (altura * altura);

    String classificacao;

            if(imc< 18.5)

    {
        classificacao = "Abaixo do peso";
    } else if(imc >=18.5&&imc <=24.9)

    {
        classificacao = "Peso ideal";
    } else

    {
        classificacao = "Acima do peso";
    }

            System.out.printf("Seu IMC é: %.2f\n",imc);
            System.out.println("Classificação: "+classificacao);

            sc.close();
}
    }




