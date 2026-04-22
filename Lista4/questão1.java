package Lista4;

import javax.swing.*;
import java.util.Scanner;

public class questão1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1, num2, num3;
        System.out.println("Digite tres números , e indique qual deles é o maior:");
        System.out.println("Digite o primeiro número:");
        num1 = sc.nextInt();
        System.out.println("Digite o segundo número:");
        num2 = sc.nextInt();
        System.out.println("Digite o terceiro número:");
        num3 = sc.nextInt();

        if (num1 > num2 && num1 > num3) {
            System.out.println("o primeiro número e o maior");
        } else {
            if (num2 > num1 && num2 > num3) {
                System.out.println("O segundo e maior:");

            }else {
                System.out.println("o terceiro numero e maior");
        }


        }



        }


    }
