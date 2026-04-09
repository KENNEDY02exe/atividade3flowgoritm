package Lista_3;

import java.util.Scanner;

public class questão_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int idade;
        System.out.println("insira sua idade:");
        idade = sc.nextInt();
        sc.close();

        if (idade >= 16) {
            System.out.println("pode votar:");
        } else {
            System.out.println("nao pode votar:");
        }


    }
}
