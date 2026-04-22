package Lista4;

import java.util.Scanner;

public class questão5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num;
        System.out.println("Insira um número,e verifique se ele esta entre 100 e 200");
        System.out.println("Digite um número");
        num=sc.nextInt();

        if (num>=100 && num<=200){
            System.out.println("O número esta dentro do limite");

        }else{
            if (num<100){
                System.out.println("O número esta abaixo do limite");

            }else{
                if (num>200){
                    System.out.println("O número ultrapassou o limite");
                }
            }

        }
    }

}

