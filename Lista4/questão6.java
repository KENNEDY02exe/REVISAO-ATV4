package Lista4;

import java.util.Scanner;

public class questão6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double num1, num2, resultado;
        char operador;

        System.out.println("CAUCULADORA SIMPLES");
        System.out.println("Digite primeiro número: ");
        num1 = sc.nextInt();
        System.out.println("Digite operador: ");
        operador=sc.next().charAt(0);
        System.out.println("Digite segundo número: ");
        num2 = sc.nextInt();
        sc.close();

        resultado = 0;
        if (operador == '+'){
            resultado = num1 + num2;
        }
        else {
            if (operador == '-'){
                resultado = num1 - num2;
            }
            else{
                if (operador == '*'){
                    resultado = num1 * num2;
                }
                else{
                    if (operador == '/'){
                        resultado = num1 / num2;
                    }
                }
            }
        }

        System.out.printf("Resultado: " +resultado);
    }
}
