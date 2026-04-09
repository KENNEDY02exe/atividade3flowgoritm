package Lista_3;

import java.util.Scanner;

public class questão_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int idade;

        System.out.println("Digite sua idade e descubra se é maior ou menor de idade: ");
        idade = sc.nextInt();
        sc.close();

        if (idade >= 18){
            System.out.println("Maior de idade");
        }
        else {
            System.out.println("Menor de idade");
        }
    }
}
