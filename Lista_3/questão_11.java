package Lista_3;

import java.util.Scanner;

public class questão_11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int  num;

        System.out.println("Digite um número e descubra se ele é divisível por 5:");
        num = sc.nextInt();
        sc.close();

        if (num % 5 == 0) {
            System.out.println("O número e divisível por 5");
        }
            else{
                System.out.println("O número não é divisível");
            }


    }
}
