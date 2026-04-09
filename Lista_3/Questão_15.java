package Lista_3;

import java.util.Scanner;

public class Questão_15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int lado1, lado2, lado3;

        System.out.println("Insira os 3 lados do triangulo a seguir:");
        System.out.println("lado 1 primeiro:");
        lado1 = sc.nextInt();
        System.out.println("lado 2 segundo:");
        lado2 = sc.nextInt();
        System.out.println("lado 3 por ultimo:");
        lado3 = sc.nextInt();

        if (lado1 + lado2 > lado3) {
            System.out.println("A soma dos dois primeiros lados formam um triangulo");

        } else {
            System.out.println("A soma dos dois lados nao forma um triangulo");

        }
    }
}
