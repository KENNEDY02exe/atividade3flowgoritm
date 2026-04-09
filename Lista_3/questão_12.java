package Lista_3;

import java.util.Scanner;

public class questão_12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num1, num2, num3, maior, menor;


        System.out.println("Digite 3 números  e saiba qual é o maior e o menor:");
        System.out.println("Digite o primeiro número:");
        num1 = sc.nextInt();
        System.out.println("Digite o segundo número:");
        num2 = sc.nextInt();
        System.out.println("Digite o terceiro número:");
        num3 = sc.nextInt();

        if (num1 > num2 && num1 > num3) {
            maior = num1;
        } else {
            if (num2 > num1 && num2 > num3) {
                maior = num2;
            } else {
                maior = num3;
            }
        }


        if (num1 < num2 && num1 < num3) {
            menor = num1;
        } else {
            if (num2 < num1 && num2 < num3) {
                menor = num2;
            } else {
                menor = num3;
            }
        }

        System.out.printf("Maior: %d%n", maior);
        System.out.printf("Menor %d%n", menor);
    }
}
