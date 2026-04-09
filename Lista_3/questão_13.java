package Lista_3;

import java.util.Scanner;

public class questão_13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int ano;

        System.out.println("Digite o ano e descubra se ele é bissexto ou não: ");
        ano = sc.nextInt();

        if (ano % 400 == 0) {
        }
        if (!(ano % 100 == 0)) {
        }
        if (ano % 4 == 0) {
            System.out.println("Ano bissexto");
        } else {
            System.out.println("Não é bissexto");
        }

    }
}
