package Lista_3;

import java.util.Scanner;

public class questão_10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num1, num2;

        System.out.println("Digite dois números e veja se eles são iguais");
        System.out.println("Digite 1° número:");
        num1 = sc.nextInt();
        System.out.println("Digite 2° número");
        num2 = sc.nextInt();

        if (num1 == num2){
            System.out.println("São iguais");
        }
        else {
            System.out.println("São diferentes");
        }
    }
}
